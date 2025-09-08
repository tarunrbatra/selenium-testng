package tb.practice;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlightSearch {

	public static void main(String[] args) throws InterruptedException {
		WebDriver webDriver = new ChromeDriver();

		webDriver.get("https://www.spicejet.com/");
		webDriver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement fromCitydropdown = webDriver.findElement(By.xpath("//div[@data-testid='to-testID-origin']"));
		fromCitydropdown.click();
		
		//from Amritsar city
		WebElement fromCity = webDriver.findElement(By.xpath("//div[contains(text(),'ATQ')]"));
		fromCity.click();

		Thread.sleep(1000);

		//to Chandigarh city
		WebElement toCity = webDriver.findElement(By.xpath("//div[contains(text(),'BLR')]"));
		toCity.click();
		
		// select todays date
		LocalDate date = LocalDate.now();
		System.out.println(date.getYear()  + "-" + date.getMonth().getDisplayName(TextStyle.FULL, Locale.UK)  + "-" + date.getDayOfMonth());
		date.getYear();
		date.getMonth().getDisplayName(TextStyle.FULL, Locale.UK);
		date.getDayOfMonth();
		String monthDiv = "div[data-testid='undefined-month-" + date.getMonth().getDisplayName(TextStyle.FULL, Locale.UK) + "-" + date.getYear() + "']";
		String dayDiv = "div[data-testid='undefined-calendar-day-" + date.getDayOfMonth() + "']";
		
		WebElement todayElement = webDriver.findElement(By.cssSelector(monthDiv + " " + dayDiv));
		todayElement.click();
		
		// selecting passengers
		WebElement dropdown = webDriver.findElement(By.xpath("//div[@data-testid='home-page-travellers']/div[2]"));
		System.out.println("Passengers are " + dropdown.getText());

		dropdown.click();
		
		WebElement addAdult = webDriver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']"));
		
		//adding 5 passengers
		for(int i=1; i<=5; i++) {
			addAdult.click();
		}
		
		Thread.sleep(1000);

		//adding 1 child
		WebElement addChild = webDriver.findElement(By.xpath("//div[@data-testid='Children-testID-plus-one-cta']"));
		addChild.click();

		WebElement doneButton = webDriver.findElement(By.xpath("//div[@data-testid='home-page-travellers-done-cta']"));
		doneButton.click();
		
		System.out.println("Passengers are " + dropdown.getText());
		
		// click search
		WebElement clickSearch = webDriver.findElement(By.xpath("//div[@data-testid='home-page-flight-cta']"));
		clickSearch.click();

		
	}

}
