package Steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SubmitFormsStep
{
    @Given("user is at signup page")
    public void user_is_at_signup_page()
    {
        System.out.println("At signup page");

    }
    @When("user enters {string} inside form")
    public void user_enters_inside_form(String name)
    {
        System.out.println("Entered name-"+ name);
    }
    @When("user enters age as {int}")
    public void user_enters_age_as(Integer Age)
    {
        System.out.println("Entered Age-"+Age);
    }
    @When("user confirm gender as {string}")
    public void user_confirm_gender_as(String Gender)
    {
        System.out.println("Entered Gender-"+Gender);
    }
    @Then("user gets created")
    public void user_gets_created()
    {
        System.out.println("user created");

    }

}
