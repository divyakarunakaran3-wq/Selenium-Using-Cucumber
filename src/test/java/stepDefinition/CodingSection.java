package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CodingSection {

	@Given("user hit the JODI matrimony url")
	public void user_hit_the_jodi_matrimony_url() {
	 
		System.out.println("I will set the URL");
	}
	@Given("user click the signup button")
	public void user_click_the_signup_button() {
	   
		System.out.println("I will set the UserName");
	}
	@Given("user enters the username and password in the singup section")
	public void user_enters_the_username_and_password_in_the_singup_section() {
	   
		System.out.println("I will set the password");
	}
	@Given("user clicks the create account button")
	public void user_clicks_the_create_account_button() {
	   
		System.out.println("I will click the signup button");
	}
	@Given("user will be navigate to the home page")
	public void user_will_be_navigate_to_the_home_page() {
		
		System.out.println("I can see the home page");
	}
	@When("user enters the criteria and click the search button")
	public void user_enters_the_criteria_and_click_the_search_button() {
	   
		System.out.println("I click the search button");
	}
	@Then("user can see the profiles")
	public void user_can_see_the_profiles() {
		
		System.out.println("I can see the profiles");
	}
	
	@Given("user enters the {string} and {string} in the singup section")
	public void user_enters_the_and_in_the_singup_section(String username, String password) {
	    
		System.out.println(username + " " + password);
	}

}
