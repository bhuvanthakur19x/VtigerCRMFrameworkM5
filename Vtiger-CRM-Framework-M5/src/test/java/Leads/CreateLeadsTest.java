package Leads;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateLeadsTest {
	public static void main(String[] args) {
		
	//openBrowser
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://localhost:8888/index.php?action=Login&module=Users");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	// login
			WebElement username = driver.findElement(By.name("user_name"));
			username.sendKeys("admin");
			WebElement password = driver.findElement(By.name("user_password"));
			password.sendKeys("admin" + Keys.ENTER);
	
	

}
}