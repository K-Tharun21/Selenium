package TestNG;

import org.testng.annotations.Test;

public class UsingThreadPollingFlag {

	@Test(threadPoolSize = 2, invocationCount = 2)
	public void Login() {
		System.out.println("Login");
	}
	@Test(priority = 2)
	public void Register() {
		System.out.println("Register");
	}
	@Test(priority = 1)
	public void create() {
		System.out.println("Create");
	}
}
