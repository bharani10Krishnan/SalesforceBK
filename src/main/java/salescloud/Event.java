package salescloud;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import BaseClass.BasePage;
import BaseClass.ExplicitWait;

public class Event extends BasePage {
	By OpenTitle = By.xpath("//h3[text()='Open Activities']");
	By openActivity= By.name("event");
	By Sub = By.xpath("//a[@title='Combo (New Window)']");
	By Call = By.xpath("/html/body/div[2]/ul/li[1]/a");
	By RemainCheck = By.xpath("//input[@id='reminder_select_check']");
	By Save = By.name("save");
	
	
	public void openActivities() {			//Creating the new Event
		ExplicitWait.addWait(driver, OpenTitle);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(OpenTitle));
		driver.findElement(openActivity).click();
	}
	
	public void subject() {					//Filling those fields in the event page.
		driver.findElement(Sub).click();
		
		Set<String> kit=driver.getWindowHandles();
		List<String>hug = new ArrayList<String>(kit);
		driver.switchTo().window(hug.get(1));
		driver.findElement(Call).click();
		driver.switchTo().window(hug.get(0));
		driver.findElement(RemainCheck).click();
		driver.findElement(Save).click();
	}
}
