package tb.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Events {

	public static void main(String[] args) {
		WebDriver webDriver = new ChromeDriver();
		webDriver.get("https://www.amazon.co.uk/");
		webDriver.manage().window().maximize();

		WebElement element = webDriver.findElement(By.xpath("//a[@id='nav-link-accountList']"));

		Actions actions = new Actions(webDriver);
		actions.moveToElement(element).contextClick().build().perform();

		WebElement searchBoxElement = webDriver.findElement(By.id("twotabsearchtextbox"));
		//enter search string in CAPS
		actions.moveToElement(searchBoxElement).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform();

		
		webDriver.getWindowHandles();
		webDriver.switchTo().window("");
		
	}

}
