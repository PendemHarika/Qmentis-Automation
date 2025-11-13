import { Page } from '@playwright/test';

export class EmployeePage {
  readonly page: Page;
  constructor(page: Page) {
    this.page = page;
  }

  async waitForEmployeePageLoad() {
    // Implement wait for Employee Management page to load
    await this.page.waitForLoadState('networkidle');
    // Optionally, wait for a unique element
  }

  async clickAddEmployee() {
    await this.page.click('button:has-text("Add")');
  }

  async enterFirstName(firstName: string) {
    await this.page.fill('input[name="firstName"]', firstName);
  }

  async enterLastName(lastName: string) {
    await this.page.fill('input[name="lastName"]', lastName);
  }

  async enterEmployeeId(employeeId: string) {
    await this.page.fill('input[name="employeeId"]', employeeId);
  }

  async enterOtherDetails(otherDetails: Record<string, string>) {
    // Fill other details as per the provided data
    // Example: await this.page.fill('input[name="email"]', otherDetails.email);
    for (const [key, value] of Object.entries(otherDetails)) {
      await this.page.fill(`input[name="${key}"]`, value);
    }
  }

  async clickSaveEmployee() {
    await this.page.click('button:has-text("Save")');
  }

  async waitForEmployeeSave() {
    // Wait for save to complete, e.g., success toast or redirect
    await this.page.waitForTimeout(1000); // Replace with a better wait if possible
  }

  async verifyEmployeeExists(firstName: string, lastName: string, employeeId: string): Promise<boolean> {
    // Implement logic to verify employee exists in the list
    // For example, search for the employee and check if present
    await this.page.fill('input[placeholder="Search"]', `${firstName} ${lastName}`);
    await this.page.press('input[placeholder="Search"]', 'Enter');
    await this.page.waitForTimeout(1000); // Wait for search results
    const employeeRow = await this.page.locator(`text=${firstName} ${lastName}`).first();
    return await employeeRow.isVisible();
  }
}
