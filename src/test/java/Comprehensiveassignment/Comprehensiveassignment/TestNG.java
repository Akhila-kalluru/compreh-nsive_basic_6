package Comprehensiveassignment.Comprehensiveassignment;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestNG {

   WebDriver driver;

   @BeforeClass
   public void setup() {
       WebDriverManager.chromedriver().setup();
       driver = new ChromeDriver();
       driver.manage().window().maximize();
       driver.get("https://nocode.autify.com/");
   }

   @Test
   (groups = {"smoke", "regression"})
   public void verifyHomePageTitle() {
       String actualTitle = driver.getTitle();
       String expectedTitle = "Autify NoCode Web Automation"; // adjust if needed

       System.out.println("Home Page Title: " + actualTitle);
       Assert.assertTrue(actualTitle.contains("Autify"), "Title mismatch!");
   }

   @Test(groups = {"regression"})
   public void clickStartFreeTrial() throws InterruptedException {
       WebElement startFreeTrialButton = driver.findElement(
               By.xpath("//a[contains(text(),'Start Free Trial')]"));
       startFreeTrialButton.click();

       Thread.sleep(2000);

       String actualTitle = driver.getTitle();
       System.out.println("After click title: " + actualTitle);

       Assert.assertTrue(actualTitle.length() > 0, "Navigation failed!");
   }

   @Test(groups = {"regression"})
   public void verifySignupWithoutData() throws InterruptedException {
       driver.findElement(By.xpath("//button[@name='commit']")).click();

       Thread.sleep(2000);

       // Example assertion (you should adjust locator)
       boolean isDisplayed = driver.findElement(By.tagName("form")).isDisplayed();
       Assert.assertTrue(isDisplayed, "Signup form not displayed!");
   }

   @AfterClass
   public void teardown() {
       driver.quit();
   }
}


