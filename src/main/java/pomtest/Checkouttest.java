package pomtest;

import org.testng.annotations.Test;

import pomclass.Checkoutpage;

public class Checkouttest extends Baseclasss
{
	@Test
public void last() throws Exception {
	Checkoutpage cp=new Checkoutpage(driver);
	cp.screenshot();
	cp.checkmthd();
	
}
}
