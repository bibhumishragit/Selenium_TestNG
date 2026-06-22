package utilities;

import driver.DriverManager;
import org.openqa.selenium.*;

import java.util.List;

public class ElementUtils {
    WebDriver driver;

    public ElementUtils() {
        driver = DriverManager.getDriver();
    }

    public WebElement getElement(By locator) {
        return driver.findElement(locator);
    }
    public List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }
    public void click(By locator) {
        getElement(locator).click();
    }
    public void click(WebElement element) {
        element.click();
    }
    public void type(By locator, String text) {
        WebElement element = getElement(locator);
        element.clear();
        element.sendKeys(text);
    }
    public String getText(By locator) {
        return getElement(locator).getText();
    }
    public String getattributedetails(By locator,String attribute){
        return getElement(locator).getDomAttribute(attribute);
        }
    public boolean isDisplayed(By locator) {
        try{
            WebElement element=getElement(locator);
            return element.isDisplayed();
        }
        catch (NoSuchElementException | StaleElementReferenceException e) {
            return false;
        }
    }
}
