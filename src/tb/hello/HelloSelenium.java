package tb.hello;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HelloSelenium {

	public static void main(String[] args) {

		System.out.println("Hello from Selenium");
		
		
		// If this is not explicitly set, SaleniumManager will try to download the latest driver. Not required, so not using...
		//System.setProperty("webdriver.chrome.driver", "C:\\Users\\tb\\chromedriver-win64\\chromedriver.exe");
		
		WebDriver webDriver = new ChromeDriver();
		
		webDriver.get("https://www.google.com");
		
		System.out.println("getCurrentUrl " + webDriver.getCurrentUrl());
		System.out.println("getTitle " + webDriver.getTitle());
		
		// close only current window
		webDriver.close();

		// also close associated windows
		webDriver.quit();

	}

}
