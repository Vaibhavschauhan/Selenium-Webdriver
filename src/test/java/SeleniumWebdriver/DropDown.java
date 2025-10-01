package SeleniumWebdriver;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement drpCountryEle = driver.findElement(By.xpath("//select[@id='country']"));
		
		//Select dropdown
		Select drpCountry= new Select(drpCountryEle);
//		drpCountry.selectByValue("canada");
//		drpCountry.selectByIndex(4);
//		drpCountry.selectByValue("France");
		List<WebElement> options=drpCountry.getOptions();
		System.out.println(options.size());
		for (int i = 0; i < options.size(); i++) {
			System.out.println(options.get(i).getText());
		}
	}

}
