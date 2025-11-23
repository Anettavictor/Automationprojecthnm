package pomtest;

import org.testng.annotations.Test;

import pomclass.Topselectpage;

public class Topselecttest extends Baseclasss{
	@Test
public void topmethod() {
Topselectpage pg=new Topselectpage(driver);
pg.newclick();
pg.zoomclick();
pg.crossit();
pg.sizeselection();

}
}
