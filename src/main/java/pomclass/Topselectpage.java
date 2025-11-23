package pomclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class Topselectpage {
	WebDriver driver;
	@FindBy(xpath = "//*[@id=\"main-content\"]/div/div[1]/section/div/ul/li[1]/article/div[1]/div[1]/a/div/div/span/img")
	WebElement blacktop;

	@FindBy(xpath = "//*[@id=\"main-content\"]/div[1]/div/div/div[1]/div/ul/li[1]/div/button")
	WebElement zoomin;
	
	@FindBy(xpath="//*[@id=\"main-content\"]/div[1]/div/div/div[1]/div/div[2]/div[2]/div/div/button")
	WebElement cross;
	
	@FindBy(xpath="//*[@id=\"sizeButton-0\"]")
	WebElement size;
	
	@FindBy(xpath="//*[@id=\"add-to-bag-button\"]")
	WebElement addbtn;
	
	@FindBy(xpath="//*[@id=\"sticky-header-component\"]/div/div[2]/ul/li[4]/div[1]/button")
	WebElement cartbtn;

	public Topselectpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void titlecheck()
	{
	String exptitle="Bomber jacket - Black - Ladies | H&M IN";
	String actualtitle=driver.getTitle();
	Assert.assertEquals(exptitle, actualtitle,"success");
	
	System.out.println("successfully asserted");
	}

	public void newclick() {
		blacktop.click();
	}
    //public void zoomclick() {
	// Actions doubleact=new Actions(driver);
	// WebElement doubleclickit=driver.findElement(zoomin);
	// doubleact.doubleClick(doubleclickit).perform(); This type of action without
	// using web element is done using when we use By

	public void zoomclick() {
		Actions doubleact = new Actions(driver);
		doubleact.doubleClick(zoomin).perform();
	}
	
	public void crossit() {
		cross.click();
	}
	
	public void sizeselection() {
		size.click();
		addbtn.click();
		cartbtn.click();
		
	}

}
