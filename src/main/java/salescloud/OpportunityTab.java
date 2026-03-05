package salescloud;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import BaseClass.BasePage;
import BaseClass.ExplicitWait;
import BaseClass.ScreenSHot;



public class OpportunityTab extends BasePage{
	
	By oppTab = By.xpath("//a[text()='Opportunities']");
	By newOpp = By.name("new");
	By Popup = By.id("tryLexDialogX");
	By OppName = By.xpath("//input[@id='opp3']");
	By Look_Up = By.id("opp4_lkwgt");
	By Search_Btn = By.id("lksrch");
	By Go = By.name("go");
	By resultAcc = By.xpath("//a[text()='SalesProject_2661164']");
	By Close = By.id("opp9");
	By CloseDate = By.xpath("//*[@id=\"calRow6\"]/td[1]");
	By dropdown = By.id("opp11");
	By Save_Btn = By.name("save");
	
	
	public void clickOppTab() {				//Navigating to the opportunity tab
		driver.findElement(oppTab).click();
		
	}
	
	
	
	
	public void oppDetails() {						//Creating new Opportunity
		driver.findElement(newOpp).click();
		driver.findElement(OppName).sendKeys(ps.getProperty("OpportunityName"));
		driver.findElement(Look_Up).click();
		String got=driver.getWindowHandle();
		Set<String> gig=driver.getWindowHandles();
		List<String> hoot= new ArrayList<String>(gig);
		driver.switchTo().window(hoot.get(1));
		driver.switchTo().frame("searchFrame");
		driver.findElement(Search_Btn).sendKeys(ps.getProperty("AccName"));;
		driver.findElement(Go).click();
		driver.switchTo().parentFrame();
		driver.switchTo().frame("resultsFrame");
		driver.findElement(resultAcc).click();
		driver.switchTo().window(got);
	}

	public void close() {
		driver.findElement(Close).click();
		driver.findElement(CloseDate).click();
		ExplicitWait.addWait(driver, dropdown);
		Select sel =  new Select(driver.findElement(dropdown));
		sel.selectByVisibleText("Proposal/Price Quote");
		
	}
	
	public void save() throws IOException {
		driver.findElement(Save_Btn).click();
		ScreenSHot.takeScreenshot("OppurtunityCreated");
	}
	

}
