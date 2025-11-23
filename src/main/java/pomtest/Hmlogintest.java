package pomtest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import pomclass.Hmloginpage;

public class Hmlogintest extends Baseclasss
{
	@Test
 public void enterit() throws Exception {
			Hmloginpage ob=new Hmloginpage(driver);
		  
		    ob.login();
	        ob.clickit();	
	        ob.pass();
	        ob.subclick();
	
}
}