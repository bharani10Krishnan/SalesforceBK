package salescloud;

import org.openqa.selenium.By;
import BaseClass.BasePage;
import BaseClass.ExplicitWait;

public class HomePage extends BasePage{
	
	//By dropDown= By.xpath("//div[@id='tsid']");
	//By Service = By.xpath("//a[text()='Service']");
	By label = By.xpath("//span[@id='tsidLabel']");
	//By serviceLabel = By.xpath("//a[text()='Service']");
	By Sales = By.linkText("Sales");
	By cloudBtn = By.xpath("//div[@id='tsid']");
	By AccTab = By.xpath("//a[text()='Accounts']");
	By Pop_up = By.xpath("//a[@id='tryLexDialogX']");
	
	
	
	public void sales() {								//Switching the clouds
		String lab = driver.findElement(label).getText();
		System.out.println(lab);
		
		if(lab.equals("Service")==true) {
			driver.findElement(cloudBtn).click();
			driver.findElement(Sales).click();
		}
	}
	public void acc_Tab() throws InterruptedException {			//Navigating to the account tab
		//driver.findElement(dropDown).click();
		//driver.findElement(Service).click();
		
		driver.findElement(AccTab).click();
		ExplicitWait.addWait(driver, Pop_up);
		driver.findElement(Pop_up).click();
	}
	
}
