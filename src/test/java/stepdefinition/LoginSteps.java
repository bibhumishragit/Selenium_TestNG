package stepdefinition;

import driver.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.MyAccountPage;
import utilities.ConfigReader;

public class LoginSteps {
    LoginPage loginPage = new LoginPage();


    @Given("user opens application")
    public void openApplication() {
        DriverManager.getDriver().get(ConfigReader.getProperty("url"));
    }

    @When("user logs in {string} {string}")
    public void login(String username, String password) throws InterruptedException {
        //loginPage.signinpopup();
        loginPage.login();
        loginPage.login(username,password);
    }

    @When("user logs in to application")
    public void userlogin() throws InterruptedException {
        loginPage.login();
        String username=ConfigReader.getProperty("Username");
        String password=ConfigReader.getProperty("Password");
        loginPage.login(username,password);
    }


}
