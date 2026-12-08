/**
 * TC-CY-01: Verify learner login, resource enrollment, and profile navigation (Cypress)
 */
describe('LearnPath E2E - Resource Enrollment & Learner Flow', () => {
  let testEmail;
  const testPassword = 'Password@123';
  const targetResourceTitle = 'The Complete React Developer Course';

  before(() => {
    const apiUrl = Cypress.env('apiUrl');
    testEmail = `cypress_learner_${Date.now()}@test.com`;

    cy.request('POST', `${apiUrl}/auth/register`, {
      name: 'Cypress Learner',
      email: testEmail,
      password: testPassword,
      role: 'learner',
    }).then((res) => {
      expect(res.status).to.eq(201);
      const token = res.body.token;
      cy.request({
        method: 'POST',
        url: `${apiUrl}/onboarding/skip`,
        headers: { Authorization: `Bearer ${token}` },
        body: {},
      }).its('status').should('eq', 200);
    });
  });

  it('signs in, enrolls in a curated learning resource, and verifies persistence', () => {
    const apiUrl = Cypress.env('apiUrl');
    cy.intercept('POST', `${apiUrl}/auth/login`).as('loginReq');
    cy.intercept('POST', `${apiUrl}/enrollments`).as('enrollReq');

    // 1. Sign in via UI
    cy.visit('/login');
    cy.get('input[type="email"]').type(testEmail);
    cy.get('input[type="password"]').type(testPassword);
    cy.contains('button[type="submit"]', 'Sign In').click();

    cy.wait('@loginReq').its('response.statusCode').should('eq', 200);
    cy.url().should('include', '/dashboard');

    // 2. Navigate to Resource Library
    cy.get('nav a[href="/resources"]').click();
    cy.url().should('include', '/resources');
    cy.contains('h1', 'Resource Library').should('be.visible');

    // 3. Open Browse Resources modal, search, and enroll
    cy.contains('button', 'Browse Resources').click();
    cy.get('input[placeholder="Search resources..."]').type('React');
    cy.contains('h4', targetResourceTitle)
      .closest('.flex.items-start.justify-between')
      .within(() => {
        cy.contains('button', 'Add').click();
      });

    cy.wait('@enrollReq').its('response.statusCode').should('be.oneOf', [200, 201]);

    // 4. Verify enrolled resource renders and persists across reload
    cy.contains('h3', targetResourceTitle).should('be.visible');
    cy.reload();
    cy.contains('h3', targetResourceTitle).should('be.visible');
    cy.screenshot('TC-CY-01_resource_enrolled');
  });
});
