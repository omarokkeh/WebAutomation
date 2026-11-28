package day04;

import java.time.Duration;

import org.jspecify.annotations.NonNull;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LearnAlerts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
        ChromeDriver  driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.automationtesting.in/Alerts.html");
       
    
        WebDriverWait wait = new WebDriverWait(
               driver, Duration.ofSeconds(10)
            );

            // Locate and click the button that displays the Simple Alert
     //          wait.until(ExpectedConditions.elementToBeClickable(
      //         By.xpath("//button[contains(@onclick,'alertbox')]")
      //      )).click();
            
           // String text = driver.switchTo().alert().getText();
         //   System.out.println(text);
         //  driver.switchTo().alert().accept();
        
      //confirmation 
     //   wait.until(ExpectedConditions.elementToBeClickable(
       // By.partialLinkText("Alert with OK & Cancel"))
       // ).click();
            
       // wait.until(ExpectedConditions.elementToBeClickable(By.id("CancelTab"))).click();
        
       // driver.switchTo().alert().dismiss();

        
        wait.until(ExpectedConditions.elementToBeClickable(
                By.partialLinkText("Alert with Textbox")
            )).click();
    	wait.until(ExpectedConditions.elementToBeClickable(By.id("Textbox"))).click();
    driver.switchTo().alert().sendKeys("twest");
    driver.switchTo().alert().dismiss();
    
	}

}
