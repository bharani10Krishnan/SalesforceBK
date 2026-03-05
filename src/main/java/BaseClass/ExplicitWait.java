package BaseClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait {
public static WebDriverWait wait;
	
	public static WebElement addWait(WebDriver driver, By by) {		//Explicit wait for By locators.
		 wait = new WebDriverWait(driver, Duration.ofMillis(20000));
		 WebElement element =wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		return element;
	}
	
	public static WebElement addWait(WebDriver driver, WebElement element) {		//Explicit wait for the webElement.
		wait = new WebDriverWait(driver, Duration.ofMillis(20000));
		WebElement element1=wait.until(ExpectedConditions.visibilityOf(element));
		return element1;
		
	}

}
