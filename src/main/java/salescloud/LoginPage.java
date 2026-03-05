package salescloud;

import org.openqa.selenium.By;

import BaseClass.BasePage;

public class LoginPage extends BasePage {
	
	
	By Username = By.xpath("//input[@id='username']");
	By Password = By.xpath("//input[@id='password']");
	By Login_Btn = By.xpath("//input[@id='Login']");
	
	
	
	public void login() throws InterruptedException {		//Salesforce login 
		driver.findElement(Username).sendKeys(ps.getProperty("uSername"));
		Thread.sleep(4000);
		driver.findElement(Password).sendKeys(ps.getProperty("pAssword"));
		driver.findElement(Login_Btn).click();
	}
	
	

}
