package browseropening;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
//import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Chromeopen {
	//@Test

	//public static void method() throws InterruptedException
	public static void main(String[] args) throws InterruptedException {
	{
		WebDriverManager.chromedriver().setup();
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		
		WebElement username=driver.findElement(By.name("username"));
		username.sendKeys("Admin");
		WebElement password=driver.findElement(By.name("password"));
		password.sendKeys("admin123");
		Thread.sleep(500);
		WebElement button=driver.findElement(By.xpath("//button[@type='submit']"));
		button.click();
		Thread.sleep(5000);
		driver.navigate().refresh();
		Thread.sleep(5000);
		
		driver.navigate().back();
		Thread.sleep(1000);
		driver.navigate().forward();
		Thread.sleep(1000);
		WebElement admin=driver.findElement(By.className("oxd-main-menu-item"));
		admin.click();
		Thread.sleep(1000);
		WebElement selectonet=driver.findElement(By.xpath("oxd-select-text oxd-select-text--active"));
		Select select=new Select(selectonet);
	select.selectByIndex(01);
		
		
		
		
		
		
	
	}
	}

}
