package pomtest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Hmhomepage;

public class Hmhometest extends Baseclasss
{
	@Test
	public void homeing() {
		Hmhomepage ob=new Hmhomepage(driver);
		ob.home();
		ob.cloth();
	 
	}
	
	
}
