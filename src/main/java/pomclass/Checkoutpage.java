package pomclass;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Checkoutpage {
WebDriver driver;

@FindBy(xpath="//*[@id=\"sidebar-sticky-boundary\"]/div/div/div[2]/div/section/div/div/div/div[3]/button")
WebElement checkoutbtn;

public Checkoutpage(WebDriver driver) {
	this.driver = driver;
	PageFactory.initElements(driver,this);
}

public void screenshot() throws Exception
	{
	File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s, new File("C:\\Users\\ANETTA VICTOR\\Desktop\\SELENIUM\\scrnshot\\hnmscrnshot.png"));
	System.out.println("scrnshot saved successfully");
	
	Thread.sleep(4000);
}

public void checkmthd() {
	checkoutbtn.click();

}
}
