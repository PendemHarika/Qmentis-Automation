package utils;

import io.cucumber.core.logging.Logger;
import io.cucumber.core.logging.LoggerFactory;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;


public class Utils {
    private static final long IMPLICIT_TIME = 5;

    private WebDriver driver;
    private Actions action;
    private JavascriptExecutor js;

    public Utils(WebDriver driver) {
        this.driver = driver;
        action = new Actions(driver);
        js = (JavascriptExecutor) driver;
    }

    public void clickElement(By locator) {
        getWebElement(locator).click();
    }

    public void clickAndWaitElement(By locator, int timer) {
        getWebElement(locator).click();
    }

    public void doubleClick(By locator) {
        action.doubleClick(getWebElement(locator));
    }

    public void jsClickElement(By locator) {
        js.executeScript("arguments[0].click();", getWebElement(locator));
    }

    public void inputText(By locator, String sText) {
        getWebElement(locator).sendKeys(sText);
    }

    public void clearAndInputText(By locator, String sText) {
        WebElement ele = getWebElement(locator);
        ele.clear();
        ele.sendKeys(sText);
    }

    public void clearInput(By locator, String sText) {
        getWebElement(locator).clear();
    }

    public void scrollToElement(By locator) {
        js.executeScript("arguments[0].scrollIntoView(true);", getWebElement(locator));
    }

    public void hoverOverElement(By locator){
        WebElement ele = getWebElement(locator);
        Actions action = new Actions(driver);
        action.moveToElement(ele).perform();
    }

    public String getText(By locator) {
        try {
            String elText = getWebElement(locator).getText();
            return elText;
        } catch (Exception e) {
            return null;
        }
    }

    public String getAttribute(By locator, String sAttrKey) {
        return getWebElement(locator).getAttribute(sAttrKey);
    }

    public boolean isElementPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public boolean isAttributePresent(By locator, String sAttrKey) {
        try {
            String value = getWebElement(locator).getAttribute(sAttrKey);
            if (value != null) {
                return true;
            }
        } catch (Exception e) {
        }
        return false;
    }

    public boolean isElementVisible(By locator, long iTimeInSeconds) throws Exception{
        try {
            waitUntilElementIsVisible(locator, iTimeInSeconds);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isElementVisible(By locator) throws Exception {
        return isElementVisible(locator, IMPLICIT_TIME);
    }

    public boolean isAlertVisible(By locator) {
        try {
            waitForAlert(5);
            return true;
        } catch (NoAlertPresentException e) {
            return false;
        }
    }

    public void waitUntilElementIsVisible(By locator, long iTimeout) throws Exception {

        try {
            new WebDriverWait(driver, Duration.ofSeconds(iTimeout)).until(ExpectedConditions.visibilityOfElementLocated(locator));
        }catch (Exception e){
            throw new Exception(e);
        }
    }

    public void waitUntilElementIsVisible(By locator, long iTimeout, String errorMessage) throws Exception {
        try {
            waitUntilElementIsVisible(locator, iTimeout);
        } catch (Exception e) {
            throw new Exception(e);
        }
    }

    public void waitUntilElementIsInVisible(By locator, long iTimeout) {
        new WebDriverWait(driver, Duration.ofSeconds(iTimeout)).until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public void waitForAlert(long iTimeout) {
        new WebDriverWait(driver, Duration.ofSeconds(iTimeout)).until(ExpectedConditions.alertIsPresent());
    }

    public void waitUntilElementIsClickable(By locator, long iTimeout) {
        new WebDriverWait(driver, Duration.ofSeconds(iTimeout)).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitTillClickableAndClick(By locator, long iTimeout) {
        for (int counter = 0; counter < iTimeout; counter++) {
            try {
                clickElement(locator);
                break;
            } catch (ElementClickInterceptedException | StaleElementReferenceException | NoSuchElementException e) {
            }
        }
    }

    public void waitForFrameAndSwitch(By locator, long iTimeout) {
        new WebDriverWait(driver, Duration.ofSeconds(iTimeout)).until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    public int getMatchingXpathCount(By locator) {
        return getMatchingWebElements(locator).size();
    }

    public void switchToFrame(By locator) {
        this.driver.switchTo().frame(getWebElement(locator));
    }

    public void switchToDefault() {
        this.driver.switchTo().defaultContent();
    }

    public String takeScreenshotAndSave(String screensShotName) {
        final File scrFile = takeScreenShot();
        final String destDir = "";
        final String destFile = screensShotName + ".png";
        String filePath = destDir + File.separator + destFile;
        try {
            FileUtils.copyFile(scrFile, new File(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Screenshot not saved properly." + e.getMessage());
        }
        return filePath;
    }

    public String takeScreenshotAndSave() {
        final File scrFile = takeScreenShot();
        final String destDir = "";
        final String destFile = "Screenshot" + "_" + getCurrentTime() + ".png";
        String filePath = destDir + File.separator + destFile;
        try {
            FileUtils.copyFile(scrFile, new File(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Screenshot not saved properly." + e.getMessage());
        }
        return filePath;
    }

    public void openNewWindowWithURL(String sURL) {
        js.executeScript("window.open()");
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(1));
        driver.get(sURL);
    }

    public void closeCurrentWindow() {
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        this.driver.close();
        if (tabs.size() != 0) {
            driver.switchTo().window(tabs.get(0));
        }
    }

    private File takeScreenShot() {
        return ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);
    }

    public void acceptAlert() {
        this.driver.switchTo().alert().accept();

    }

    public void dismissAlert() {
        this.driver.switchTo().alert().dismiss();

    }

    public void switchToWindow(String windowHandle) {
        this.driver.switchTo().window(windowHandle);

    }

    public void switchToNewWindow() {
        String sMainWindow = this.driver.getWindowHandle();
        Set<String> windowHandles = this.driver.getWindowHandles();
        if (windowHandles.size() < 2) {
            throw new NoSuchWindowException("No new window was found available to switch");
        }
        for (String sWin : windowHandles) {
            if (!sWin.equalsIgnoreCase(sMainWindow))
                driver.switchTo().window(sWin);
        }
    }

    public WebElement getWebElement(By locator) {
        return this.driver.findElement(locator);
    }

    public List<WebElement> getMatchingWebElements(By locator) {
        try {
            this.driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(IMPLICIT_TIME));
            List<WebElement> webElements = this.driver.findElements(locator);
            return webElements;
        } catch (Exception e) {
            return null;
        }
    }

    public void refresh() {
        driver.navigate().refresh();
    }

    public void highLightElement(WebElement element) {
        js.executeScript("arguments[0].style.border='3px solid red'", element);
    }

    public List<WebElement> findElements(By locator) {
        try {
            List<WebElement> webElements = driver.findElements(locator);
            return webElements;
        } catch (Exception e) {
            return null;
        }
    }
    public static String getCurrentTime(){
        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new java.util.Date());
        return timeStamp;
    }
}