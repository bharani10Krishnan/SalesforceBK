package salescloud;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import BaseClass.BasePage;
import BaseClass.ExplicitWait;
import BaseClass.ScreenSHot;

public class AccCreatedPage extends BasePage {
	By Contact_related = By.xpath("//h3[text()='Contacts']");
	By NewContact = By.xpath("//input[@name=\"newContact\"]");
	By save_Btn = By.name("save");
	By erro_msg = By.xpath("//div[@class='errorMsg']");
	By lastName = By.xpath("//input[@id='name_lastcon2']");
	
	
	public void getContact() {			//This method for creating new contact
		ExplicitWait.addWait(driver, Contact_related);
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].scrollIntoView();", driver.findElement(Contact_related));
		driver.findElement(NewContact).click();
	}
	
	
	//The below method is for generating the error message without giving the mandatory fields and then saving the contact.
	
	public void contactpage() throws IOException {	
		driver.findElement(save_Btn).click();
		String errorMsgs = driver.findElement(erro_msg).getText();
		System.out.println(errorMsgs);
		ExplicitWait.addWait(driver, driver.findElement(erro_msg));
		
		ScreenSHot.takeScreenshot("ContactErrorMsg");
		driver.findElement(lastName).sendKeys(ps.getProperty("contactlast"));
		driver.findElement(save_Btn).click();
	}
}
