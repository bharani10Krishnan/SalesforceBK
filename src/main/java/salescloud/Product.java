package salescloud;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import BaseClass.BasePage;
import BaseClass.ExplicitWait;

public class Product extends BasePage {
	
	By Product = By.xpath("//h3[text()='Products']");
	By addProd = By.xpath("//input[@value='Add Product']");
	/*By filtering = By.id("PricebookEntrycol0");
	By keyword = By.id("search");
	By Search_Btn = By.xpath("//input[@id='save_filter_PricebookEntry']");*/
	By checkBox = By.id("01u2w000003A7oG");
	By selectProduct=By.name("edit");
	By quantity = By.xpath("//input[@id='Quantity01u2w000003A7oG']");
	By save = By.name("save");
		
	
	
	////////Adding the product and their quantity to the opportunity
	
	public void product() {	
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", driver.findElement(Product));
	}
	
	public void newprod() {
		driver.findElement(addProd).click();
	}
	
	/*public void filter() {
		Select sel = new Select(driver.findElement(filtering));
		sel.selectByVisibleText("Product Code");
		driver.findElement(keyword).sendKeys(ps.getProperty("productcode"));
		driver.findElement(Search_Btn).click();
	}*/
	
	public void getProduct() {
		ExplicitWait.addWait(driver, checkBox);
		driver.findElement(checkBox).click();
		driver.findElement(selectProduct).click();
	}
	
	public void quantityProd() {
		driver.findElement(quantity).sendKeys(ps.getProperty("Quantity"));
		driver.findElement(save).click();
	}
}

