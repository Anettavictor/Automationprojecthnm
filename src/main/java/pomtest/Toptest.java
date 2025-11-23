package pomtest;

import org.testng.annotations.Test;

import pomclass.Toppage;

public class Toptest extends Baseclasss{
	@Test
	public void testmthd(){
		Toppage obj=new Toppage(driver);
		obj.searchtop();
		obj.copypaste();
		obj.clickbtn();
		
	}
}
