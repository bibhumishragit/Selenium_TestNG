package stepdefinition;

import io.cucumber.java.en.When;
import pages.MyAccountPage;

public class UserDetailsSteps {
    MyAccountPage myAccountpage = new MyAccountPage();


    @When("user modifies the user profile {string} {string} {string}")
    public void updateprofile(String fname, String lname, String telephone){
        myAccountpage.clickeditaccount();
        myAccountpage.update_userdetails(fname,lname,telephone);
    }
}
