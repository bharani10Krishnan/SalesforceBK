package salescloud;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.Select;

import BaseClass.BasePage;
import BaseClass.ExplicitWait;

public class Task extends BasePage{
	
	
	
	By OpenTitle = By.xpath("//h3[text()='Open Activities']");
	By newTask = By.xpath("//input[@name='task']");
	By Sub = By.xpath("//a[@title='Combo (New Window)']");
	By Call = By.xpath("/html/body/div[2]/ul/li[1]/a");
	By Status = By.id("tsk12");
	By RemainCheck = By.xpath("//input[@id='reminder_select_check']");
	By Save = By.name("save");
	
	
	
	public void openTask() {				//Creating new task
		ExplicitWait.addWait(driver, OpenTitle);
		JavascriptExecutor je = (JavascriptExecutor)driver;
		je.executeScript("arguments[0].scrollIntoView();", driver.findElement(OpenTitle));
		driver.findElement(newTask).click();
	}
	
	public void subject() {
		driver.findElement(Sub).click();
		
		Set<String> kit=driver.getWindowHandles();
		List<String>hug = new ArrayList<String>(kit);
		driver.switchTo().window(hug.get(1));
		driver.findElement(Call).click();
		driver.switchTo().window(hug.get(0));
	}
	
	public void statusSelection() throws IOException {
		Select sel = new Select(driver.findElement(Status));
		sel.selectByVisibleText("In Progress");
		driver.findElement(RemainCheck).click();
		driver.findElement(Save).click();
	}
	
	
}
