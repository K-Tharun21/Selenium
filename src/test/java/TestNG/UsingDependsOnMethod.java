package TestNG;

import org.testng.annotations.Test;

public class UsingDependsOnMethod {

	@Test(dependsOnMethods = "Register")

	public void Login() {
		System.out.println("Login");
	}
	@Test
	public void Register() {
		System.out.println("Register");
	}
	@Test
	public void create() {
		System.out.println("Create");
	}
}
