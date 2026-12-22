package stepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	
	@Before
	public void beforeScenario() {
		
		System.out.println("JODI matrimony Browser launched successfully");
	}
	
	@After
    public void afterScenario() {
		
		System.out.println("JODI matrimony Browser closed successfully");
	}

}
