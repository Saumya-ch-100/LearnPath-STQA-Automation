const { spawn } = require('child_process');
const fs = require('fs');
const path = require('path');

const rootDir = path.resolve(__dirname, '..');
const services = [
  {
    name: 'backend',
    cwd: path.join(rootDir, 'LearnPath', 'backend'),
    args: ['start'],
  },
  {
    name: 'frontend',
    cwd: path.join(rootDir, 'LearnPath', 'frontend'),
    args: ['run', 'dev', '--', '--host', '0.0.0.0', '--port', '5173', '--strictPort'],
  },
];

for (const svc of services) {
  const envPath = path.join(svc.cwd, '.env');
  const envExamplePath = path.join(svc.cwd, '.env.example');
  if (!fs.existsSync(envPath) && fs.existsSync(envExamplePath)) {
    fs.copyFileSync(envExamplePath, envPath);
    console.log(`[start] Created ${path.relative(rootDir, envPath)} from .env.example`);
  }

  const nodeModulesPath = path.join(svc.cwd, 'node_modules');
  if (!fs.existsSync(nodeModulesPath)) {
    console.error(`[start] Missing ${path.relative(rootDir, nodeModulesPath)}. Run "npm install" in ${path.relative(rootDir, svc.cwd)}.`);
    process.exit(1);
  }
}

const npmCmd = process.platform === 'win32' ? 'npm.cmd' : 'npm';
const isPosix = process.platform !== 'win32';
let shuttingDown = false;

const children = services.map((svc) => {
  const child = spawn(npmCmd, svc.args, {
    cwd: svc.cwd,
    stdio: 'inherit',
    detached: isPosix,
  });

  child.on('error', (err) => {
    console.error(`[start] Failed to launch ${svc.name}: ${err.message}`);
    shutdown(1);
  });

  child.on('exit', (code, signal) => {
    if (shuttingDown) return;
    const reason = signal ? `signal ${signal}` : `code ${code}`;
    console.error(`[start] ${svc.name} exited unexpectedly (${reason}). Stopping remaining services.`);
    shutdown(code && code !== 0 ? code : 1);
  });

  return child;
});

function killTree(child, sig) {
  if (!child.pid) return;
  try {
    if (isPosix) {
      // Kill the process group so npm's spawned node/vite child does not linger on port 5050/5173.
      process.kill(-child.pid, sig);
    } else {
      child.kill(sig);
    }
  } catch (_) {
    // Ignore ESRCH if the process has already exited.
  }
}

function shutdown(exitCode = 0) {
  if (shuttingDown) return;
  shuttingDown = true;
  children.forEach((child) => killTree(child, 'SIGTERM'));
  setTimeout(() => {
    children.forEach((child) => killTree(child, 'SIGKILL'));
    process.exit(exitCode);
  }, 500).unref();
}

process.on('SIGINT', () => shutdown(0));
process.on('SIGTERM', () => shutdown(0));
