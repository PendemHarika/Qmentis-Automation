# RestAssured-Cucumber Maven Project

This project is a Maven-based RestAssured-Java automation framework using Cucumber and TestNG.

## Project Structure
- `src/test/java/pojo/`: Contains POJO classes.
- `src/test/java/gluecode/`: Step Definitions and Shared Class.
- `src/test/java/tests/`: Test Runner classes.
- `src/test/resources/features/`: Cucumber Feature files.
- `src/test/resources/propertiesfile/`: Configuration files (e.g., config.properties, testng.xml).

## Important Notes

1. **Import Statements**:
   - Ensure all Java classes have the correct import statements.
   - Example Path: `src/test/java/gluecode/LoginSteps.java`

2. **Maven Profiles**:
   - Profiles are configured in `pom.xml` for specific test execution.
   - Example Path: `pom.xml`

3. **TestNG Suite Configuration**:
   - The TestNG suite is defined in `testngSuite.xml`.
   - Example Path: `src/testngSuite.xml`

4. **Dependencies**:
   - Ensure all dependencies are correctly specified in `pom.xml`.
   - Example Path: `pom.xml`

5. **Running Tests**:
   - Use Maven commands to execute tests with specific profiles.
   - Example: `mvn test -P run-suite-xml`

6. **Feature Files**:
   - Place all Cucumber feature files in the designated directory.
   - Example Path: `src/test/resources/features/`

7. **Configuration Files**:
   - Ensure all configuration files are properly set up for test execution.
   - Example Path: `src/test/resources/propertiesfile/config.properties`
