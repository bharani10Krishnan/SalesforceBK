package salescloud;

import java.io.IOException;


import org.openqa.selenium.By;
import BaseClass.BasePage;
import BaseClass.ScreenSHot;

public class AccHomePage extends BasePage {
	
	By acc_New = By.xpath("//input[@name='new']");
	By save= By.name("save");
	By error_Msg = By.xpath("//div[@id='errorDiv_ep']");
	By acc_Name = By.xpath("//input[@id='acc2']");
	
	//By details = By.xpath("//*[@id=\"efpViews_5002w00000iKzdz_option1\"]");
	//By delete = By.name("del");
	
	
	
	
	
	public void accNewPage() throws InterruptedException {	//Clicking the new account button
		driver.findElement(acc_New).click();
	}
	
	public void captureError() throws IOException {		//Capturing error message without entering the mandatory fields in the new account page
		driver.findElement(save).click();
		String errormsg = driver.findElement(error_Msg).getText();
		System.out.println(errormsg);
		ScreenSHot.takeScreenshot("Accerrors");
	}
	
	public void accName() {		//Entering the mandatory fields and creating the account.
		driver.findElement(acc_Name).sendKeys(ps.getProperty("AccName"));
		driver.findElement(save).click();
	}
	
}
