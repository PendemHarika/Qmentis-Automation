import { test, expect } from '@playwright/test';
import { LoginPage } from '../pages/login-page';
import { HomePage } from '../pages/home-page';
import { EmployeePage } from '../pages/employee-page';
import { addEmployeeData } from '../test-data/add-employee-data.json';

// Test Case: TC_002 - Verify add employee functionality in orange hrm application
test.describe('Add Employee Functionality', () => {
  let loginPage: LoginPage;
  let homePage: HomePage;
  let employeePage: EmployeePage;

  test.beforeEach(async ({ page }) => {
    loginPage = new LoginPage(page);
    homePage = new HomePage(page);
    employeePage = new EmployeePage(page);
    await page.goto('https://orangehrm-demo-6x.orangehrmlive.com/');
  });

  test('should create a new employee with provided details', async ({ page }) => {
    // Login
    await loginPage.enterUsername(addEmployeeData.adminUsername);
    await loginPage.enterPassword(addEmployeeData.adminPassword);
    await loginPage.clickLogin();
    await homePage.waitForHomePageLoad();

    // Navigate to Employee Management
    await homePage.navigateToEmployeeManagement();
    await employeePage.waitForEmployeePageLoad();

    // Add Employee
    await employeePage.clickAddEmployee();
    await employeePage.enterFirstName(addEmployeeData.firstName);
    await employeePage.enterLastName(addEmployeeData.lastName);
    await employeePage.enterEmployeeId(addEmployeeData.employeeId);
    await employeePage.enterOtherDetails(addEmployeeData.otherDetails);
    await employeePage.clickSaveEmployee();
    await employeePage.waitForEmployeeSave();

    // Assertion: Employee should be created with the provided details
    const employeeExists = await employeePage.verifyEmployeeExists(addEmployeeData.firstName, addEmployeeData.lastName, addEmployeeData.employeeId);
    expect(employeeExists).toBeTruthy();
  });
});
