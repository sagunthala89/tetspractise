package firstmavenproject.seleniumproj;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Amezonopen {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
WebDriverManager.edgedriver().setup();
EdgeDriver driver=new EdgeDriver();

	driver.get("www.amezon.com");
	
	WebElement searchbox=driver.findElement(By.id("twotabsearchtextbox"));
	searchbox.sendKeys("mobiles");
	WebElement button=driver.findElement(By.id("nav-search-submit-button"));
	button.click();
	System.out.println("success");
	

}
}
