package tb.practice;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ShopCart {

	public static void main(String[] args) throws InterruptedException {

		WebDriver webDriver = new ChromeDriver();
		// webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));

		webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		webDriver.get("https://rahulshettyacademy.com/seleniumPractise/");

		List<String> items = new ArrayList<>();
		items.add("Cucumber");
		items.add("Carrot");
		List<WebElement> webElements = webDriver.findElements(By.cssSelector("h4.product-name"));

		for (WebElement element : webElements) {
			// System.out.println(element.getText().split(" - ")[0]);
			int itemsAdded = 0;
			if (items.contains(element.getText().split(" - ")[0])) {
				int index = webElements.indexOf(element);
				System.out.println(element.getText() + " present at " + index);

				// click add to cart button
				//webDriver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(index).click(); // Bad practice to search by text
				webDriver.findElements(By.xpath("//div[@class='product-action']")).get(index).click();

				itemsAdded++;
			}
			if (itemsAdded == items.size()) {
				break;
			}

		}
		
		webDriver.findElement(By.xpath("//a[@class='cart-icon']")).click();

		webDriver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();

		//Thread.sleep(2000);

		webDriver.findElement(By.xpath("//button[text()='Place Order']")).click();
		
		//select country
		WebElement dropdown = webDriver.findElement(By.tagName("select"));
		Select select = new Select(dropdown);
		
//		Thread.sleep(2000);
		
		select.selectByValue("United Kingdom");

		webDriver.findElement(By.xpath("//input[@class='chkAgree']")).click();

		webDriver.findElement(By.xpath("//button[text()='Proceed']")).click();

	}

}
