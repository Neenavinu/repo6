package task2;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MagnetoLuma {

	public static void main(String[] args)throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","C:\\Users\\Admin\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://magento.softwaretestingboard.com/");
		//driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		try {
		Thread.sleep(1000);
		Alert alert = driver.switchTo().alert();  
		alert.dismiss();
		}
		catch(NoAlertPresentException e)
		{e.printStackTrace();}
		
		
		
		driver.findElement(By.partialLinkText("Create")).click();
		
		driver.findElement(By.id("firstname")).sendKeys("Neena");
		driver.findElement(By.id("lastname")).sendKeys("Sebastian");
		driver.findElement(By.name("email")).sendKeys("neenasebastina91@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Neena123$");
		driver.findElement(By.id("password-confirmation")).sendKeys("Neena123$");
		driver.findElement(By.xpath("//*[@id=\"form-validate\"]/div/div[1]/button/span")).click();
		//driver.close();
	}

}
