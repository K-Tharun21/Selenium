package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		
		//1:- convert physical file to java obj
		FileInputStream fis = new FileInputStream("./src/test/resources/data.properties");
		
		//2:-create an obj for properties
		Properties prop = new Properties();
		
		//3:- Load the dats from java obj to properties obj
		prop.load(fis);
		
		//4:- Fetch the data using key
		String d = prop.getProperty("url");
		String a= prop.getProperty("browser");
		String t = prop.getProperty("username");
		String l = prop.getProperty("password");
		String k = prop.getProperty("timeouts");
		System.out.println(d);
		System.out.println(a);
		System.out.println(t);
		System.out.println(l);
		System.out.println(k);
		
	}
}
