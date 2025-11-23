package pomclass;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Hmloginpage {
	WebDriver driver;

	@FindBy(id="email")
	WebElement hmemail;
	
	@FindBy(xpath = "//*[@id='__next']/main/div/form/div[2]/button")
	WebElement submit;
	
	@FindBy(xpath="//*[@id=\"password\"]")
	WebElement passtext;
	
	@FindBy(xpath="//*[@id=\"password\"]")
	WebElement presssubmit;

	public Hmloginpage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	//public void valueset(String emailid) {
		//hmemail.sendKeys(emailid);
	
//	}
	public void login() throws Exception {
		FileInputStream f=new FileInputStream("C:\\Users\\ANETTA VICTOR\\Downloads\\deets.xlsx");
		XSSFWorkbook wbook=new XSSFWorkbook(f);
		XSSFSheet shee=wbook.getSheet("mailid");
		int rowcountt=shee.getLastRowNum();
		
		
		for(int i=1;i<=rowcountt;i++)
		{
		 String emailid=shee.getRow(i).getCell(0).getStringCellValue();
		 
		 System.out.println("emailid:"+emailid);
		
		
		  hmemail.sendKeys(emailid);
		    //edits
		    
		 driver.navigate().refresh();
		
		}
	}
	public void clickit() {

		submit.click();
		
	}
	
	public void pass() throws Exception 
	{
		FileInputStream s=new FileInputStream("C:\\Users\\ANETTA VICTOR\\Downloads\\pawdlist.xlsx");
		XSSFWorkbook wbook=new XSSFWorkbook(s);
		XSSFSheet sheetts=wbook.getSheet("pwdslist");
		int rowcounting=sheetts.getLastRowNum();
		
		for(int i=1;i<=rowcounting;i++) {
			String passwdd=sheetts.getRow(i).getCell(0).getStringCellValue();
			
			
		System.out.println("password:"+passwdd);
		passtext.sendKeys(passwdd);
		}
	}
	
	public void subclick() {
		presssubmit.click();
	}
}
