@smoketest
Feature: Manual Monoline Policy Creation and Sync
  This feature verifies the manual creation of a monoline policy in Salesforce and its synchronization into Nexsure for an existing client.

  Background:
    Given the user navigates to the Salesforce login page
    And logs in with username "harika.pendam@us.lockton.com.cbqa" and password "Qualizeal@123"
    And the user is on the Core Broking homepage

  Scenario: Verify manual monoline policy creation and sync
    When the user selects an existing client account
    And creates a new opportunity with mandatory details
    And selects coverages and creates a monoline policy
    Then the policy should be created successfully in Salesforce
    And the policy should be synchronized with Nexsure
    And the policy status should change from Pending to Bound