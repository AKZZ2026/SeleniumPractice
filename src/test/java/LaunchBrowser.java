

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchBrowser {

public static void main(String[] args) throws InterruptedException {
	
WebDriverManager.chromedriver().setup();

WebDriver driver = new ChromeDriver();

driver.get("https://www.flipkart.com");
driver.manage().window().maximize();
driver.manage().window().minimize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

WebElement closeicon = driver.findElement(By.xpath("//span[text()='✕']"));	
closeicon.click();	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
