package pages;

import org.openqa.selenium.By;
import utilities.Waitutils;

public class LoginPage extends BasePage{
    Waitutils waitelement=new Waitutils();
    MyAccountPage myaccount=new MyAccountPage();

    By username = By.xpath("//input[@id='input-email']");
    By password = By.xpath("//input[@id='input-password']");
    By loginBtn = By.xpath("//input[@value='Login']");
    By popup=By.className("b3wTlE");
    By Myaccount=By.xpath("(//span[contains(text(),\"My account\")])[2]");


    public void enterUsername(String user) {
        waitelement.waitForElementVisible(username);
        elementUtil.type(username,user);
    }

    public void enterPassword(String pass) {
        elementUtil.type(password,pass);
    }

    public void clickLogin() {
        elementUtil.click(loginBtn);
    }

    public void signinpopup(){
        waitelement.waitForElementVisible(popup);
        elementUtil.isDisplayed(popup);
        elementUtil.click(popup);
    }

    public void login(){
        waitelement.waitForElementVisible(Myaccount);
        elementUtil.click(Myaccount);
    }

    public void login(String user,String pass) throws InterruptedException {
        waitelement.waitForElementVisible(username);
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
        waitelement.waitForElementVisible(myaccount.Myorders);
        Thread.sleep(5000);
    }
}
