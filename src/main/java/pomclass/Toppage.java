package pomclass;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Toppage {
	WebDriver driver;

	@FindBy(xpath = "//*[@id=\"header-search-button\"]/span[1]/svg")
	WebElement search;

	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement searchtext;

	@FindBy(xpath = "//*[@id=\"sticky-header-component\"]/div/div[2]/ul/li[1]/div[2]/div/div[2]/div/section/ul/li[1]/a")
	WebElement tocopy;

	@FindBy(xpath = "//*[@id=\"header-search-button\"]")
	WebElement btn;

	public Toppage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public void searchtop() {
		search.click();
		searchtext.click();

	}

	public void copypaste() {

		Actions cop = new Actions(driver);
		cop.keyDown(tocopy, Keys.CONTROL).sendKeys("a");
		cop.keyUp(Keys.CONTROL);
		cop.keyDown(tocopy, Keys.CONTROL).sendKeys("c");
		cop.keyUp(Keys.CONTROL);

		cop.keyDown(searchtext, Keys.CONTROL).sendKeys("v");
		cop.keyUp(Keys.CONTROL);

	}

	public void clickbtn() {
		btn.click();
	}

}
