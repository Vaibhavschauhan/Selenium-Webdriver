package SeleniumWebdriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class facebook {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/");
		driver.findElement(By.linkText("Create new account")).click();
		driver.findElement(By.name("firstname")).sendKeys("Vaibhav");
		driver.findElement(By.name("lastname")).sendKeys("Chauhan");

		WebElement drpdob =driver.findElement(By.id("day"));
		Select drpdate = new Select(drpdob);
		
		drpdate.selectByIndex(3);
		
		WebElement drpdob2 =driver.findElement(By.id("month"));
		Select drpmon = new Select(drpdob2);
		
		drpmon.selectByIndex(3);
		
		WebElement drpdob3 =driver.findElement(By.id("year"));
		Select drpyear = new Select(drpdob3);
		
		drpyear.selectByIndex(8);

		driver.findElement(By.xpath("//label[text()='Male']")).click();

		driver.findElement(By.name("reg_email__")).sendKeys("7999256642");

		driver.findElement(By.name("reg_passwd__")).sendKeys("Vaibhav@123");
		
		
		Thread.sleep(3000);
		driver.quit();
	}

}
