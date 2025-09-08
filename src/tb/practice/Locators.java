package tb.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators {

	public static void main(String[] args) throws InterruptedException {
		
		String name = "tarun";
		
		WebDriver webDriver = new ChromeDriver();
		webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		webDriver.get("https://rahulshettyacademy.com/locatorspractice//");
		
		webDriver.findElement(By.id("inputUsername")).sendKeys(name);
		webDriver.findElement(By.name("inputPassword")).sendKeys("password");
		webDriver.findElement(By.className("signInBtn")).click();

		System.out.println(webDriver.findElement(By.cssSelector("p.error")).getText());
		
		webDriver.findElement(By.linkText("Forgot your password?")).click();

		webDriver.findElement(By.cssSelector("input[placeholder='Name']")).sendKeys(name);
		
		webDriver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("tarun@email.com");
		
		//xpath with index
		webDriver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("98565655");
		webDriver.findElement(By.xpath("//input[@type='text'][3]")).clear();
		
		//xpath with parent child
		webDriver.findElement(By.xpath("//form/input[3]")).sendKeys("98565655");

		webDriver.findElement(By.className("reset-pwd-btn")).click();
		
		//css selector with parent child
		String text = webDriver.findElement(By.cssSelector("form p")).getText();
		System.out.println(text);
		String password = text.substring(text.indexOf("'")+1, text.lastIndexOf("'"));
		System.out.println(password);

		webDriver.findElement(By.className("go-to-login-btn")).click();
		
		Thread.sleep(1000);
		
		webDriver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);

		//css selector with regex
		webDriver.findElement(By.cssSelector("input[type*='pass']")).sendKeys(password);
		
		webDriver.findElement(By.className("signInBtn")).click();
		
		Thread.sleep(1000);

		Assert.assertEquals(webDriver.findElement(By.tagName("p")).getText(), "You are successfully logged in.");
		
		Assert.assertEquals(webDriver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(), "Hello " + name + ",");

		// xpath with text
		webDriver.findElement(By.xpath("//button[text()='Log Out']")).click();
		
		webDriver.close();

	}

}
