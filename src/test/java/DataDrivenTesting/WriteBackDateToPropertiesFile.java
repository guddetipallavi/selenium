package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteBackDateToPropertiesFile {
	
	public static void main(String[] args) throws IOException {
		
		//step 1 : Convert physical file to java object
		FileInputStream fis = new FileInputStream("./src/test/resources/data.properties");
		
		//step 2 : create an object of properties file
		Properties p = new Properties();
		
		//step 3 : Load the properties object
		p.load(fis);
		
		//step 4 : Enter the data to properties file
		p.put("subject", "selenium");
		
		//step 5 : Convert properties object to physical file
		FileOutputStream fos = new FileOutputStream("./src/test/resources/data.properties");
		
		//step 6 : save the property file
		p.store(fos,"updated");
		
	}

}
