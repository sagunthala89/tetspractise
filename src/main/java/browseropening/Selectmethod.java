package browseropening;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Selectmethod {

	//*public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

	//@Test
	public void function() throws InterruptedException
	{
	WebDriverManager.chromedriver().setup();
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	Thread.sleep(5000);
	WebElement searchbox=driver.findElement(By.name("q"));
	searchbox.click();
	Thread.sleep(5000);
	Select pick=new Select(searchbox);
	pick.selectByIndex(01);	
	Thread.sleep(3000);
	
}
}
