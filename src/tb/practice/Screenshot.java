package tb.practice;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Screenshot {

    public static void main(String[] args) throws IOException {

        System.out.println("Screenshot example");

        WebDriver webDriver = new ChromeDriver();
        webDriver.get("https://www.bbc.com");

        TakesScreenshot takesScreenshot = (TakesScreenshot) webDriver;
        File screenshot = takesScreenshot.getScreenshotAs(OutputType.FILE);
        System.out.println("screeshot saved at " + screenshot.toPath());

        Files.copy(screenshot.toPath(), Paths.get("C:\\Users\\tarun\\naukri\\trainings\\selenium\\bbc.png"), StandardCopyOption.REPLACE_EXISTING);

        System.out.println("screeshot copied to " + "C:\\Users\\tarun\\naukri\\trainings\\selenium\\bbc.png");

    }
}
