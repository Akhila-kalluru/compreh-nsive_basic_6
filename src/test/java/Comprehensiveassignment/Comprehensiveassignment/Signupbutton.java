package Comprehensiveassignment.Comprehensiveassignment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Signupbutton {

    public static void main(String[] args) throws InterruptedException {

        // Setup ChromeDriver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        // Step 1: Open Autify website
        driver.get("https://nocode.autify.com/");
        driver.manage().window().maximize();

        // Step 2: Accept cookies
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[contains(text(),'Accept All')]")).click();

        // Step 3: Click Start Free Trial
        Thread.sleep(2000);
        WebElement startFreeTrialButton = driver.findElement(By.xpath("//a[contains(text(),'Start Free Trial')]"));
        startFreeTrialButton.click();

        // Step 4: Click Sign Up button
        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[contains(text(),'Sign up')]")).click();

        // Print page title
        System.out.println("Page title = " + driver.getTitle());

        Thread.sleep(2000);
        driver.findElement(By.xpath("//button[@name=\"commit\"]"));
         
        
    }
}