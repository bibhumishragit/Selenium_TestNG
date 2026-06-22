package pages;

import org.openqa.selenium.By;
import utilities.Waitutils;

public class MyAccountPage extends BasePage {
    Waitutils waitelement=new Waitutils();

    By Myorders=By.xpath("//h2[normalize-space()='My Orders']");
    By Editaccount=By.xpath("//a[normalize-space()='Edit your account information']");
    By Firstname=By.id("input-firstname");
    By Lastname=By.id("input-lastname");
    By Telephone=By.id("input-telephone");
    By Continue=By.xpath("//input[@value='Continue']");

    public void clickeditaccount(){
        waitelement.waitForElementVisible(Editaccount);
        elementUtil.click(Editaccount);
    }

    public void enteruserdetails(String firstname,String lastname,String telephonenum){
        elementUtil.type(Firstname,firstname);
        elementUtil.type(Lastname,lastname);
        elementUtil.type(Telephone,telephonenum);
        elementUtil.click(Continue);
    }
    public void update_userdetails(String updatefname, String updatelname, String updatetelephone) {
        waitelement.waitForElementVisible(Firstname);
        String fname = elementUtil.getattributedetails(Firstname, "value");
        String lname = elementUtil.getattributedetails(Lastname, "value");
        String telephone = elementUtil.getattributedetails(Telephone, "value");
        enteruserdetails(updatefname, updatelname, updatetelephone);
        clickeditaccount();
        enteruserdetails(fname, lname, telephone);
    }
}
