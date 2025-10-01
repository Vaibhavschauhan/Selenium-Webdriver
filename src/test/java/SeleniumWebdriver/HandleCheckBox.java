package SeleniumWebdriver;

import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckBox {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
//		driver.findElement(By.xpath("//*[@id=\"post-body-1307673142697428135\"]/div[4]/div[2]/label")).click();
		List<WebElement> cb=driver.findElements(By.xpath("//*[@class='form-check-input' and @type='checkbox']"));
		for (int i = 0; i <cb.size(); i++) {
			cb.get(i).click();
		}
//		Thread.sleep(3000);
//		driver.quit();
	}
 
}
