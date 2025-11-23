package organization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import extra.RandomNumber;

public class CreateOrganization {
	public static void main(String[] args) throws InterruptedException {
		// open Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://localhost:8888/");

		// login
		WebElement username = driver.findElement(By.name("user_name"));
		username.sendKeys("admin");
		WebElement password = driver.findElement(By.name("user_password"));
		password.sendKeys("admin" + Keys.ENTER);

		// create organization
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.cssSelector("img[alt='Create Organization...']")).click();

		// enetering data
		String orgname = "makunai global" + RandomNumber.genrannum();
		WebElement organizationname = driver.findElement(By.name("accountname"));
		organizationname.sendKeys(orgname);

		WebElement emp = driver.findElement(By.name("employees"));
		emp.sendKeys("100");
		WebElement phone = driver.findElement(By.name("phone"));
		phone.sendKeys("1234567890");

		WebElement rating = driver.findElement(By.name("rating"));
		Select sal = new Select(rating);
		sal.selectByValue("Active");

		WebElement industry = driver.findElement(By.name("industry"));

		Select salin = new Select(industry);
		salin.selectByValue("Education");

		driver.findElement(By.name("button")).click();

		Thread.sleep(3000);

		String actualname = driver.findElement(By.id("dtlview_Organization Name")).getText();

		if (orgname.equals(actualname)) {
			System.out.println("Organiozation created successfull");
		} else {
			System.out.println("Failed......");
		}

		Actions act = new Actions(driver);
		WebElement profile = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		act.moveToElement(profile).build().perform();

		driver.findElement(By.linkText("Sign Out")).click();

//         driver.findElement(null)

		driver.quit();
	}

}
