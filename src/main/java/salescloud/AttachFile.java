package salescloud;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import BaseClass.BasePage;

public class AttachFile extends BasePage{
	
	
	By attachfile = By.xpath("//h3[text()='Notes & Attachments']");
	By attachment = By.name("attachFile");
	By search = By.id("file");
	By attach = By.xpath("//input[@id='Attach']");
	
	
	public void addAttachment() {		//Uploading the files
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].scrollIntoView();", driver.findElement(attachfile));
		driver.findElement(attachment).click();
		driver.findElement(search).sendKeys("C:\\Users\\ABCD\\Downloads\\india-holiday-calendar-2023.pdf");
		driver.findElement(attach).click();
		
	}

}
