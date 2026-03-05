package salescloud;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.Select;

import BaseClass.BasePage;

public class ContactRoles extends BasePage {
	
	By contactRole = By.xpath("//h3[text()='Products']");
	By newRole = By.name("newRole");
	By role = By.id("role0");
	By rolesave = By.name("save");
	
	
	//Adding role to the contact belonging to that particular account.
	
	public void roleTag() {		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(newRole));
		driver.findElement(newRole).click();
	}
	
	public void selectRole() {
		Select sel2 = new Select(driver.findElement(role));
		sel2.selectByVisibleText(ps.getProperty("role"));
		driver.findElement(rolesave).click();
	}
	
	
}
