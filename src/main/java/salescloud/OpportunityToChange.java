package salescloud;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import BaseClass.BasePage;
import BaseClass.ExplicitWait;
import BaseClass.ScreenSHot;

public class OpportunityToChange extends BasePage{
	By opportunity = By.xpath("//a[text()='Opportunities']");
	By existOpp = By.xpath("//a[text()='SalesProjectOpp']");
	By edit_Btn = By.xpath("//input[@name='edit']");
	By dropdown = By.id("opp11");
	
	By save_Btn = By.name("save");
	
	public void verify() throws IOException {		//After the changing the status  in task and in opportunity changing the stage.
		driver.findElement(opportunity).click();
		driver.findElement(existOpp).click();
		driver.findElement(edit_Btn).click();
		ExplicitWait.addWait(driver, dropdown);
		Select sel =  new Select(driver.findElement(dropdown));
		sel.selectByVisibleText("Closed Won");
		driver.findElement(save_Btn).click();
		ScreenSHot.takeScreenshot("OpportunityClosedWon");
	}
}
