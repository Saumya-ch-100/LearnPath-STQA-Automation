const { defineConfig } = require('cypress');

module.exports = defineConfig({
  e2e: {
    baseUrl: 'http://localhost:5173',
    viewportWidth: 1440,
    viewportHeight: 900,
    screenshotOnRunFailure: true,
    video: true,
    defaultCommandTimeout: 10000,
    env: {
      apiUrl: 'http://localhost:5050/api',
    },
    setupNodeEvents(on, config) {
      return config;
    },
  },
});
