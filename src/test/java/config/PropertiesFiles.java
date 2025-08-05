package config;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Properties;

import com.hclTech.Junits.IgnoreTestSwagLabs;

public class PropertiesFiles {
	
	public static void main(String [] args) throws IOException {
		readPropertiesfiles();
		writePropertiesfiles();
		readPropertiesfiles();
	}
	
	static Properties prop = new Properties();

	
	public static void readPropertiesfiles() throws IOException {			// readPropertiesfiles
		
			InputStream input = new FileInputStream("C:\\Users\\mchandrakala.m\\eclipse-workspace\\Junits\\src\\test\\java\\config\\connfig.properties");
			prop.load(input);
			System.out.println(prop.getProperty("browser"));
			IgnoreTestSwagLabs.browser = prop.getProperty("browser");
			
	}
	
	public static void writePropertiesfiles() throws IOException {			//writepropertiesfiles
		
		OutputStream output = new FileOutputStream("C:\\Users\\mchandrakala.m\\eclipse-workspace\\Junits\\src\\test\\java\\config\\connfig.properties");
		prop.setProperty("browser","Chrome");
		prop.setProperty("result", "pass");
		prop.store(output, null);
		
	}

}
