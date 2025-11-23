package pomclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Hmhomepage {
	WebDriver driver;

	By hmladies = By.id("ladies");
	By clothing = By.xpath("//*[@id=\"ladies-shop-by-product-/en_in/women/shop-by-product.html\"]");
	By tops = By.xpath("//*[@id=\"ladies-shop-by-product-tops-/en_in/women/shop-by-product/tops.html\"]");

	public Hmhomepage(WebDriver driver) {
		this.driver = driver;
	}

	public void home() {
		Actions act = new Actions(driver);
		WebElement ladiestext = driver.findElement(hmladies);
		act.contextClick(ladiestext).perform();

	}

	public void cloth() {
		driver.findElement(clothing).click();
		driver.findElement(tops).click();
	}
}