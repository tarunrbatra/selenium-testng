package tb.practice;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Calendar {
	
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver webDriver = new ChromeDriver();

		webDriver.get("https://www.spicejet.com/");
		webDriver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement calendarElement = webDriver.findElement(By.xpath("//div[@data-testid='departure-date-dropdown-label-test-id']"));
		calendarElement.click();
		
		// logic to select todays date
		LocalDate date = LocalDate.now();
		System.out.println(date.getYear()  + "-" + date.getMonth().getDisplayName(TextStyle.FULL, Locale.UK)  + "-" + date.getDayOfMonth());
		date.getYear();
		date.getMonth().getDisplayName(TextStyle.FULL, Locale.UK);
		date.getDayOfMonth();
		
		String monthDiv = "div[data-testid='undefined-month-" + date.getMonth().getDisplayName(TextStyle.FULL, Locale.UK) + "-" + date.getYear() + "']";
		String dayDiv = "div[data-testid='undefined-calendar-day-" + date.getDayOfMonth() + "']";
		
		WebElement todayElement = webDriver.findElement(By.cssSelector(monthDiv + " " + dayDiv));
		todayElement.click();
		
		// checking the style for disabled return calendar
		WebElement returnDateElement =  webDriver.findElement(By.xpath("//div[@data-testid=\"return-date-dropdown-label-test-id\"]"));
		String style = returnDateElement.getDomAttribute("style");
		// it should contain background-color: rgb(238, 238, 238)
		System.out.println("style " + style);
		
		Assert.assertTrue(style.contains("rgb(238, 238, 238)"));

	}

}
