package SeleniumWebdriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class vtiger {
	public static void main(String[] args) throws InterruptedException, FileNotFoundException {
		
//		FileInputStream fis = new FileInputStream("C:\\Users\\Dell\\OneDrive\\Desktop\\Selenium Wrokspace\\seleniumwebdriver\\src\\test\\resources\\testscriptdata.xlsx");
		
		
		
		
		
		
		
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("http://49.249.28.218:8888/");
		WebElement vname= driver.findElement(By.name("user_name"));
		vname.sendKeys("admin");
		WebElement vpass = driver.findElement(By.name("user_password"));
		vpass.sendKeys("admin");
		driver.findElement(By.xpath("//*[@id='submitButton']")).click();
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//*[@src='themes/softed/images/btnL3Add.gif']")).click();
		WebElement lname=driver.findElement(By.name("lastname"));
		String actlname="Spider";
		lname.sendKeys(actlname);
		WebElement titlename= driver.findElement(By.name("title"));
		String acttitlename="Satyam";
		titlename.sendKeys(acttitlename);
		
		driver.findElement(By.id("assistant")).sendKeys("Joshph");
		driver.findElement(By.id("secondaryemail")).sendKeys("abcd@gmail.com");
		driver.findElement(By.name("homephone")).sendKeys("1234567890");
		driver.findElement(By.name("otherphone")).sendKeys("0987654321");
		
		driver.findElement(By.cssSelector("input[title='Save [Alt+S]']")).click();
		String actcontact=driver.findElement(By.id("dtlview_Last Name")).getText();
		if (actcontact.equals(actlname)) {
			System.out.println("Contacts is created.");
			
		}
		
		Thread.sleep(3000);
		WebElement logoutimg = driver.findElement(By.cssSelector("img[src='themes/softed/images/user.PNG']"));
		Actions act= new Actions(driver);
		act.moveToElement(logoutimg).build().perform();
		
		driver.findElement(By.linkText("Sign Out")).click();
		
	}

}
