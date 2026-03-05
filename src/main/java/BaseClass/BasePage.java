package BaseClass;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
	public static WebDriver driver;
	public static Properties ps;
	public static WebDriverWait wait;
	
	public void opendriver() {
		///Load the properties from the "config.properties" file.
		ps=new Properties();
		try {
			ps.load(new FileInputStream("C:\\Users\\ABCD\\eclipse-workspace\\SalesForceProject\\config.properties"));
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		//Create an instance of the webDriver based on the browser type specified in the properties.
		if((ps.getProperty("browser")).equals("chrome")) {
			 driver = new ChromeDriver();
		}else if((ps.getProperty("browser")).equals("edge")) {
			driver = new EdgeDriver();
		}else if((ps.getProperty("broswer")).matches("firefox")) {
			driver = new FirefoxDriver();
		}
		//Maximizing the browser window
		driver.manage().window().maximize();
		
		//Set the implicit wait timeouts
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(2000));
		
		//Navigate the browser to the specified URL in the properties file.
		driver.get(ps.getProperty("URL"));
		
	}
	
	public void closeURL() {
		driver.quit();
	}

}
