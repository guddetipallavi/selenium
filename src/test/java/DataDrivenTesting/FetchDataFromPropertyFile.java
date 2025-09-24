package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		//step 01: Convert physical file to java object
		FileInputStream fis = new FileInputStream("./src/test/resources/data.properties");
		
		//step 02 : Create an object of properties
		Properties prop = new Properties();
		
		//step 03 : Load the data from java object to properties object
		prop.load(fis);
		
		//step 04 : Fetch the data from properties object using key
		String data = prop.getProperty("url");
		String data1 = prop.getProperty("browser");
		String data2 = prop.getProperty("username");
		String data3 = prop.getProperty("password");
		String data4 = prop.getProperty("timeouts");
		
		System.out.println(data);
		System.out.println(data1);
		System.out.println(data2);
		System.out.println(data3);
		System.out.println(data4);
		
		
		
		

	}

}
