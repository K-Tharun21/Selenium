package DataProvidersUtilization;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviders {

	@Test(dataProvider = "data")
	public void login(String un, String pwd) {
		System.out.println(un + " " + pwd);
	}
	
	@DataProvider
	public Object[][] data() {
		 Object[][] obj = new Object[2][2];
		 
		 obj[0][0]="un1";
		 obj[0][1]="pwd1";
		 
		 obj[1][0]="un2";
		 obj[1][1]="pwd2";
		 
		 return obj;
	}
}
