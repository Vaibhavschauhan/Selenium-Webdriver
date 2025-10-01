package SeleniumWebdriver;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenShot {
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.nopcommerce.com/");
		
//		1. full page ss
//		TakesScreenshot ts=(TakesScreenshot)driver;
//		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
//		File targetfile=new File("C:\\Users\\Dell\\OneDrive\\Desktop\\Selenium Wrokspace\\seleniumwebdriver\\ssfolder\\full.png");
//		sourcefile.renameTo(targetfile);
		
//		2.Capture ss of selected area
		WebElement featurepro=driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
		File fp=featurepro.getScreenshotAs(OutputType.FILE);
		File targetfile= new File("C:\\Users\\Dell\\OneDrive\\Desktop\\Selenium Wrokspace\\seleniumwebdriver\\ssfolder\\featureproduct.png");
		fp.renameTo(targetfile);
	}

}
