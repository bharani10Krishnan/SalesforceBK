package testingSalesforce;

import java.io.IOException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import BaseClass.BasePage;
import salescloud.AccCreatedPage;
import salescloud.AccHomePage;
import salescloud.AttachFile;
import salescloud.ContactRoles;
import salescloud.Event;
import salescloud.HomePage;
import salescloud.LoginPage;
import salescloud.OpportunityToChange;
import salescloud.OpportunityEdit;
import salescloud.OpportunityTab;
import salescloud.Product;
import salescloud.Task;

public class TestClass {
	
	BasePage bi = new BasePage();		//Instantiating The classes and assigning methods and variable from the class
	LoginPage li = new LoginPage();
	HomePage hi = new HomePage();
	AccHomePage ai = new AccHomePage();
	AccCreatedPage ap = new AccCreatedPage();
	OpportunityTab Op=new OpportunityTab();
	Product pi= new Product();
	ContactRoles Ci = new ContactRoles();
	Task Ti = new Task();
	Event Ei = new Event();
	AttachFile At = new AttachFile();
	OpportunityEdit Oe = new OpportunityEdit();
	OpportunityToChange Od = new OpportunityToChange();
	
	
	@BeforeSuite
	public void open() {
		bi.opendriver();
	}
	@Test(priority=1)
	public void lOgin() throws InterruptedException {			//Login into SalesForce
		li.login();
	}
	
	@Test(priority = 2)
	public void hOme() throws InterruptedException {			//Switching cloud and Navigating to account tab
		hi.sales();
		hi.acc_Tab();;
	}
	@Test(priority = 3)
	public void accountNew() throws InterruptedException, IOException {			//Creating new ACCOUNT
		ai.accNewPage();
		ai.captureError();
		ai.accName();
	}
	@Test(priority = 4)
	public void accPage() throws IOException {				//Creating new Contact to the Account 
		ap.getContact();
		ap.contactpage();
	}
	@Test(priority = 5)
	public void oppPage() {					///Creating the opportunity for that Account
		Op.clickOppTab();
		Op.oppDetails();
	}
	@Test(priority = 6)
	public void otherDetails() throws IOException {			
		Op.close();
		Op.save();
	}
	@Test(priority = 7)
	public void productChoose() {			//Choosing Product and quantity for the opportunity
		pi.product();
		pi.newprod();
	}
	@Test(priority = 8)
	public void filter() {
		//pi.filter();
		pi.getProduct();
		pi.quantityProd();
	}
	@Test(priority = 9)
	public void contactRole() {			//Assigning the ROles to the Contact associated with Account.
		Ci.roleTag();
		Ci.selectRole();
	}
	@Test(priority = 10)
	public void activitesTask() throws IOException {		//Creating new Task
		Ti.openTask();
		Ti.subject();
		Ti.statusSelection();
	}
	@Test(priority = 11)
	public void activityEvent() {		//Creating new Event
		Ei.openActivities();
		Ei.subject();
	}
	
	@Test(priority = 12)
	public void newAttachment() {		//Adding Attachment 
		At.addAttachment();
	}
	@Test(priority = 13)
	public void oppEdits() throws IOException {		//Changing the stage in the Opportunity
		Oe.OppTab();
		Oe.changeStage();
		Oe.taskRelated();
		Oe.delEvent();
	}
	@Test(priority = 14)
	public void verifyTheErrorMsgAppear() throws IOException {		//Verifying the error message appears or not while changing the stage to "CLosed WOn"
		Od.verify();
	}
	
	@AfterSuite
	public void close() {		//CLosing the driver browser and their successive windows.
		bi.closeURL();
	}
	

}
