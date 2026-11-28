package day03;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LearnMoreLocator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
        ChromeDriver  driver =new ChromeDriver();
        
        driver.manage().window().maximize();
        
        driver.get("https://katalon-demo-cura.herokuapp.com/");
        
        //driver.findElement(By.linkText("info@katalon.com")).click();
        driver.findElement(By.partialLinkText("info@katalon")).click();
        //بنستعملو اذا بدنا جزء من اللينك فقط
        //بنستعملهم اذا كان في aبالانسببكت 
        
        driver.findElement(By.id("btn-make-appointment")).click();
        
        String title = driver.findElement(By.tagName("h2")).getText();
        System.out.println(title);
        //ال قبل عشان يطبعلي الكلمة 
        
        driver.quit();
        //driver.close();
        //الي قبل بسكرو الموقع بس يخلص 

	}

}
