package tb.practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

	public static void main(String[] args) throws InterruptedException {

		System.out.println("Dropdowns");
		
		WebDriver webDriver = new ChromeDriver();
		//selectDropdown(webDriver);
		//divDropdown(webDriver);
//		dynamicDropdown(webDriver);
		autoSuggestDropdown(webDriver);
		
		webDriver.close();
	}

	private static void selectDropdown(WebDriver webDriver) {
		webDriver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		
		// select tag
		WebElement dropdown = webDriver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		Select select = new Select(dropdown);
		select.selectByIndex(1);
		
		System.out.println("Select dropdown value is " + select.getFirstSelectedOption().getText());
		
	}
	
	private static void divDropdown(WebDriver webDriver) throws InterruptedException {
		webDriver.get("https://www.spicejet.com/");
		webDriver.manage().window().maximize();
		Thread.sleep(2000);

		WebElement dropdown = webDriver.findElement(By.xpath("//div[@data-testid='home-page-travellers']/div[2]"));
		System.out.println("Passengers are " + dropdown.getText());

		dropdown.click();
		
		WebElement addAdult = webDriver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']"));
		
		//adding 5 passengers
		for(int i=1; i<=5; i++) {
			addAdult.click();
		}
		
		//adding 1 child
		WebElement addChild = webDriver.findElement(By.xpath("//div[@data-testid='Children-testID-plus-one-cta']"));
		addChild.click();

		WebElement doneButton = webDriver.findElement(By.xpath("//div[@data-testid='home-page-travellers-done-cta']"));
		doneButton.click();
		
		System.out.println("Passengers are " + dropdown.getText());

	}
	
	private static void dynamicDropdown(WebDriver webDriver) throws InterruptedException {
		webDriver.get("https://www.spicejet.com/");
		webDriver.manage().window().maximize();
		Thread.sleep(2000);

		WebElement fromCitydropdown = webDriver.findElement(By.xpath("//div[@data-testid='to-testID-origin']"));
		fromCitydropdown.click();
		
		//from Amritsar city
		WebElement fromCity = webDriver.findElement(By.xpath("//div[contains(text(),'ATQ')]"));
		fromCity.click();

		//to Chandigarh city
		WebElement toCity = webDriver.findElement(By.xpath("//div[contains(text(),'IXC')]"));
		toCity.click();
	}
	
	private static void autoSuggestDropdown(WebDriver webDriver) throws InterruptedException {
		webDriver.get("https://rahulshettyacademy.com/dropdownsPractise/");

		webDriver.findElement(By.id("autosuggest")).sendKeys("ind");
		Thread.sleep(2000);
		
		List<WebElement> webElements = webDriver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		for (WebElement element: webElements) {
			System.out.println("Value " + element.getText());
			if (element.getText().equals("India")) {
				element.click();
			} 
		}
		
	}
}
