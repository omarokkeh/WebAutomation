package day02;

import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LaunchBrowser_edge {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 WebDriverManager.edgedriver().setup();
		 EdgeDriver  driver =new EdgeDriver();
	     driver.get("https://katalon-demo-cura.herokuapp.com/");

	}

}
