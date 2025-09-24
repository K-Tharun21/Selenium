package TestNG;

import org.testng.annotations.Test;

public class UsingInvocationCount {

	@Test(invocationCount = 2)
	public void Login() {
		System.out.println("Login");
	}
	@Test(invocationCount = 3)
	public void Register() {
		System.out.println("Register");
	}
	@Test(invocationCount = 3)
	public void create() {
		System.out.println("Create");
	}

}
