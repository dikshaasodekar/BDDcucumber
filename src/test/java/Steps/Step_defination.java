package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_defination
{

    @Given("open browser")
    public void open_browser()
    {
        System.out.println("browser is opened");

    }
    @Given("user is at login page")
    public void user_is_at_login_page()
    {
        System.out.println("user is at login page");

    }

    @When("user enters username")
    public void user_enters_username()
    {
        System.out.println("user enter username");

    }

    @When("user enter password")
    public void user_enter_password()
    {
        System.out.println("user enter password");

    }

    @Then("user click on login button")
    public void user_click_on_login_button()
    {
        System.out.println("user click on login button");

    }

    @Then("home page should be visible")
    public void home_page_should_be_visible()
    {
        System.out.println("Home page visible");

    }

    @When("user enter Wrong password")
    public void user_enter_wrong_password()
    {
        System.out.println("entered wrong password");

    }

    @Then("error msg should be visible")
    public void error_msg_should_be_visible()
    {
        System.out.println("error msg visible");

    }
    @When("user enters username as {string}")
    public void user_enters_username_as(String un)
    {
        System.out.println("username entered;"+un);

    }
    @When("user enter password as {string}")
    public void user_enter_password_as(String pwd)
    {
        System.out.println("password entered;"+pwd);

    }
    @Then("home page should be visible with {string} logo text")
    public void home_page_should_be_visible_with_logo_text(String explogotext)
    {
        System.out.println("home page visible-"+explogotext);

    }

}
