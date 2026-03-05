package salescloud;

import java.io.IOException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.Select;

import BaseClass.BasePage;
import BaseClass.ExplicitWait;
import BaseClass.ScreenSHot;

public class OpportunityEdit extends BasePage {
	By opportunity = By.xpath("//a[text()='Opportunities']");
	By existOpp = By.xpath("//a[text()='SalesProjectOpp']");
	By edit_Btn = By.xpath("//input[@name='edit']");
	By dropdown = By.id("opp11");
	By error_msg = By.id("errorDiv_ep");
	By save_Btn = By.name("save");
	By cancel_btn = By.name("cancel");
	By OpenTitle = By.xpath("//h3[text()='Open Activities']");
	By edit = By.xpath("//a[text()='Edit'and@title='Edit - Record 2 - Bharanikrishnan H']");
	By Status = By.id("tsk12");
	By task_save = By.name("save");
	By delete = By.xpath("/html/body/div[1]/div[2]/table/tbody/tr/td[2]/div[7]/div[1]/div/div[2]/table/tbody/tr[2]/td[1]/a[2]");
	
	
	
	public void OppTab() {			//After creating the task and event , Navigating to the opportunity that we have created.
		driver.findElement(opportunity).click();
		driver.findElement(existOpp).click();
		driver.findElement(edit_Btn).click();
	}
	
	public void changeStage() throws IOException {		//Changing the stage to Closed Won and Capturing the error message.
		ExplicitWait.addWait(driver, dropdown);
		Select sel =  new Select(driver.findElement(dropdown));
		sel.selectByVisibleText("Closed Won");
		driver.findElement(save_Btn).click();
		String error = driver.findElement(error_msg).getText();
		System.out.println(error);
		ScreenSHot.takeScreenshot("ErrorMsgOnStageChange");
	}
	
	public void taskRelated() {				//Redirecting to the Related List of opportunity(task) and change the status to "Completed"
		driver.findElement(cancel_btn).click();
		ExplicitWait.addWait(driver, OpenTitle);
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].scrollIntoView();", driver.findElement(OpenTitle));
		driver.findElement(edit).click();
		Select sel = new Select(driver.findElement(Status));
		sel.selectByVisibleText("Completed");
		driver.findElement(task_save).click();
	}
	
	public void delEvent() {				//Deleting the event which created
		ExplicitWait.addWait(driver, OpenTitle);
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		jse.executeScript("arguments[0].scrollIntoView();", driver.findElement(OpenTitle));
		driver.findElement(delete).click();
		Alert alerts = driver.switchTo().alert();
		alerts.accept();
		
	}
}
