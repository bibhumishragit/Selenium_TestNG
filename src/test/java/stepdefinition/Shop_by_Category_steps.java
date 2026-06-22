package stepdefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ShopbyCategoeypage;

public class Shop_by_Category_steps {
    ShopbyCategoeypage sbcategory =new ShopbyCategoeypage();

    @When("User clicks to shop by Category drawer")
    public void click_drawer() throws InterruptedException {
        sbcategory.clickdrawer();
    }
    @Then("User clicks each top category options")
    public void click_top_category_options() throws InterruptedException {
        sbcategory.clicktopcategories();
    }
}
