package day04;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LeranXPATH {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
        ChromeDriver  driver =new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        
        //1-//tagname[@atteibute='value']
        //driver.findElement(By.xpath("//a[@id='btn-make-appointment']")).click();
        
        //driver.findElement(By.xpath("//a[text()='Make Appointment']")).click();
        
        //driver.findElement(By.xpath("//a[contains(@id,'make')]")).click();
        
         driver.findElement(By.xpath("//a[contains(text(),'Appointment')]")).click();

	}

}
