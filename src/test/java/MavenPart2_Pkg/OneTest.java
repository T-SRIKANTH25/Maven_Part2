package MavenPart2_Pkg;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class OneTest {

	@Test
	public void mOne() {
	
/*  //In WebDriverManager, we have all drivers and path to drivers and no need System.setProperty(driver,path) method
	WebDriverManager.chromedriver().setup(); 
	WebDriver driver=new ChromeDriver();  //here blank chrome browser is launched  
*/
		
		
	//In WebDriverManager, we have all drivers and path to drivers and no need System.setProperty(driver,path) method
	WebDriverManager.firefoxdriver().setup();
	WebDriver driver=new FirefoxDriver(); //here blank Firefox browser is launched
		
	 driver.get("https://omayo.blogspot.com/search?q=gv"); //here web page is launched and main window
	     
	 driver.manage().window().maximize(); //maximize window
	     
	     //Selenium implicit wait and also Global wait
	     //global wait can be waits for all elements
	     //Global wait means it will wait for maximum of given seconds to every element/all elements.
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15)); //Waits 15 seconds by implicitly
	     
	   //Eg: To get text
	     
	   String text=driver.findElement(By.id("pah")).getText();
	   
	   System.out.println(text);
	   
	 //Assert.assertEquals(Expected, Actual); 
	   Assert.assertEquals("PracticeAutomationHere", text);  //if it pass this step only next steps will execute
	  
	   //Assert.assertEquals(driver.findElement(By.id("pah")).getText(), "PracticeAutomationHere");  //if it pass this step only next steps will execute
	   
	   driver.close();  //This step will execute and closed browser if above steps are passed only
}

}
