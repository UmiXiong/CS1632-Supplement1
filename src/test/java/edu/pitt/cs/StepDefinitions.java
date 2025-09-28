package edu.pitt.cs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.Assert.*;

public class StepDefinitions {
	private RentACat r;
	private String listResult;
	
	// TODO: Add more member variables and methods as necessary

	private boolean state;

	@Given("a rent-a-cat facility")
	public void aRentACatFacility() {
		r = RentACat.createInstance(InstanceType.IMPL);
	}
	
	@Given("no cats")
	public void noCats() {
		// nothing to do really
	}
	
	@Given("a cat with ID {int} and name {string}")
	public void aCatWithIDAndName(Integer id, String name) {
		r.addCat(Cat.createInstance(InstanceType.IMPL, id, name));
		System.out.println("Created cat " + id + ". " + name);
	}
	
	@When("I list the cat(s)")
	public void iListTheCats() {
		listResult = r.listCats();
	}
	
	@When("I rent cat number {int}")
	public void iRentCatNumber(Integer id) {
		// TODO: Implement
		r.rentCat(id);

	}

	@When("I return cat number {int}")
	public void iReturnCatNumber(Integer id) {
		// Write code here that turns the phrase above into concrete actions
		if(r==null)
		r.returnCat(id);
	}
	
	@Then("the listing is: {string}")
	public void theListingIs(String result) {
		assertEquals(result.replaceAll("\\\\n", "\n"), listResult);
	}
	
	@Then("the rent is successful")
	public void theRentIsSuccessful() {
		// TODO: Implement.  The rent is successful if rentCat returns true.
//		fail();
	}

	@Then("the rent is unsuccessful")
	public void theRentIsUnsuccessful() {
		// TODO: Implement.  The rent is unsuccessful if rentCat returns false.
//		fail();
	}

	@Then("the return is successful")
	public void theReturnIssuccessful() {
		// TODO: Implement.  The rent is successful if rentCat returns true.
	}

	@Then("the return is unsuccessful")
	public void theReturnIsUnsuccessful() {
		// TODO: Implement.  The rent is successful if rentCat returns true.
	}
}
