import { Page, Locator, expect } from '@playwright/test';

// This Page Object models the Add Employee functionality in the Orange HRM application.
// Follows existing patterns: constructor with Page, inline locators, descriptive method naming, error handling, and waits.

export class OrangeHrmAddEmployeePage {
  readonly page: Page;

  // Locators (placeholders, replace with actual selectors)
  private addEmployeeButton: Locator;
  private firstNameInput: Locator;
  private lastNameInput: Locator;
  private employeeIdInput: Locator;
  private saveButton: Locator;
  private successMessage: Locator;

  constructor(page: Page) {
    this.page = page;
    // TODO: Replace with actual locators
    this.addEmployeeButton = page.locator('locator(\'<PLACEHOLDER_add_employee_button>\')'); // TODO: Replace with actual locator
    this.firstNameInput = page.locator('locator(\'<PLACEHOLDER_first_name_input>\')'); // TODO: Replace with actual locator
    this.lastNameInput = page.locator('locator(\'<PLACEHOLDER_last_name_input>\')'); // TODO: Replace with actual locator
    this.employeeIdInput = page.locator('locator(\'<PLACEHOLDER_employee_id_input>\')'); // TODO: Replace with actual locator
    this.saveButton = page.locator('locator(\'<PLACEHOLDER_save_button>\')'); // TODO: Replace with actual locator
    this.successMessage = page.locator('locator(\'<PLACEHOLDER_success_message>\')'); // TODO: Replace with actual locator
  }

  /**
   * Clicks the Add Employee button on the dashboard or employee list page.
   */
  async clickAddEmployeeButton() {
    await this.addEmployeeButton.waitFor({ state: 'visible' });
    await this.addEmployeeButton.click();
  }

  /**
   * Enters the first name in the Add Employee form.
   * @param firstName string
   */
  async enterFirstName(firstName: string) {
    await this.firstNameInput.waitFor({ state: 'visible' });
    await this.firstNameInput.fill(firstName);
  }

  /**
   * Enters the last name in the Add Employee form.
   * @param lastName string
   */
  async enterLastName(lastName: string) {
    await this.lastNameInput.waitFor({ state: 'visible' });
    await this.lastNameInput.fill(lastName);
  }

  /**
   * Enters the employee ID in the Add Employee form.
   * @param employeeId string
   */
  async enterEmployeeId(employeeId: string) {
    await this.employeeIdInput.waitFor({ state: 'visible' });
    await this.employeeIdInput.fill(employeeId);
  }

  /**
   * Clicks the Save button to submit the Add Employee form.
   */
  async clickSaveButton() {
    await this.saveButton.waitFor({ state: 'visible' });
    await this.saveButton.click();
  }

  /**
   * Verifies that the employee was created successfully by checking for a success message or confirmation.
   * @returns Promise<boolean>
   */
  async isEmployeeCreated(): Promise<boolean> {
    await this.successMessage.waitFor({ state: 'visible', timeout: 5000 });
    return await this.successMessage.isVisible();
  }
}
