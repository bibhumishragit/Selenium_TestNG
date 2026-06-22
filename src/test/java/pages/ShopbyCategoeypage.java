package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;
import utilities.Waitutils;

import java.util.List;

public class ShopbyCategoeypage extends  BasePage{
    Waitutils waitelement=new Waitutils();
    SoftAssert sa=new SoftAssert();

    By shopdrawer=By.xpath("//a[normalize-space()='Shop by Category']");
    By categorydrawer=By.xpath("//div[contains(@class,'flex-column active')]");
    By allCategories=By.xpath("//nav[@class='navbar no-expand navbar-light bg-default vertical']//li//a//div[2]//span");
    By headingcategory=By.xpath("//h1[@class='h4']");

    public void clickdrawer() throws InterruptedException {
        waitelement.waitForElementVisible(shopdrawer);
        elementUtil.click(shopdrawer);
        waitelement.waitForElementVisible(categorydrawer);
        sa.assertTrue(elementUtil.isDisplayed(categorydrawer),"Drawer displayed");
        Thread.sleep(2000);
    }

    public void clicktopcategories() throws InterruptedException {
        List<WebElement> alltopcategories= elementUtil.getElements(allCategories);
        for(int i=0; i<alltopcategories.size();i++){
            Thread.sleep(2000);
            if(!elementUtil.isDisplayed(allCategories)){
                clickdrawer();
            }
            alltopcategories=elementUtil.getElements(allCategories);
            WebElement categoryoption=alltopcategories.get(i);
            elementUtil.click(categoryoption);
            waitelement.waitForElementVisible(headingcategory);
            System.out.println("The heading displayed::"+elementUtil.getText(headingcategory));
            //sa.assertTrue(elementUtil.getText(headingcategory).contains(alltopcategories.get(i).getText()),"Selected Category Displayed");

        }
    }
}
