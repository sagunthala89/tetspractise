package browseropening;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class facebook {
	public static void main(String[]args) throws InterruptedException
	{
	
	WebDriverManager.chromedriver().setup();
	ChromeDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://letcode.in/alert");
	WebElement simplealert=driver.findElement(By.id("accept"));
	simplealert.click();
	Thread.sleep(2000);
	driver.switchTo().alert().accept();
	Thread.sleep(8000);
	WebElement confirm=driver.findElement(By.id("confirm"));
	confirm.click();
	Thread.sleep(2000);
	driver.switchTo().alert().dismiss();
	Thread.sleep(8000);
	WebElement prompt=driver.findElement(By.id("prompt"));
	prompt.click();
	Alert alert=driver.switchTo().alert();
	Thread.sleep(2000);
	
	alert.sendKeys("SAGU");	
	System.out.println(alert.getText());
	
	alert.accept();
	Thread.sleep(5000);		
	
	
	
	}

}
