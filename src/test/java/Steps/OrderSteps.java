package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class OrderSteps
{
    @Given("user should get logged in")
    public void user_should_get_logged_in()
    {
        System.out.println("Logged in");
    }

    @Given("user should be at orders page")
    public void user_should_be_at_orders_page()
    {
        System.out.println("At order page");
    }

    @When("user click on current orders")
    public void user_click_on_current_orders()
    {
        System.out.println("Click on current order");
    }

    @Then("user should see currently placed order")
    public void user_should_see_currently_placed_order()
    {
        System.out.println("Currently placed order visible");
    }

    @When("user click on past orders")
    public void user_click_on_past_orders()
    {
        System.out.println("Click on past order");
    }

    @Then("user should see previously placed order")
    public void user_should_see_previously_placed_order()
    {
        System.out.println("Previously placed order visible");
    }

    @When("user click on cancel orders")
    public void user_click_on_cancel_orders()
    {
        System.out.println("click on cancel order");
    }

    @Then("user should see canceled order info")
    public void user_should_see_canceled_order_info()
    {
        System.out.println("Canceled order visible");

        String actresult="Hi";
        String expresult="Hello";

        Assert.assertEquals(actresult,expresult);   //className.methodName(actResult,expResult)
    }
}
