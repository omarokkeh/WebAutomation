package day02;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        WebDriverManager.chromedriver().setup();
        ChromeDriver  driver =new ChromeDriver();
        //way 01
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        //way 02
        //driver.navigate().to("https://katalon-demo-cura.herokuapp.com");
        
        //اذا عنا تيست كيس فيها back and forward بنستخدم navigate 
        //driver.navigate().back();
        //driver.navigate().forward();
        
       //by id:
         driver.findElement(By.id("btn-make-appointment")).click();
         driver.findElement(By.id("txt-username")).sendKeys("John Doe");
         driver.findElement(By.id("txt-password")).sendKeys("ThisIsNotAPassword");
         driver.findElement(By.id("btn-login")).click();
        
       //by name:
       //driver.findElement(By.name("username")).sendKeys("John Doe");
       //driver.findElement(By.name("password")).sendKeys("ThisIsNotAPassword");
       
        
	}
	

}
