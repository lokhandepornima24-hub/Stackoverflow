package demo;

import java.security.Key;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.Keys;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    // TODO: Write Test Cases Here

     public void testCase01(){
     System.out.println("Start Test case: testCase01");
     driver.get("https://stackoverflow.com/");
     String url=driver.getCurrentUrl();
     if(url.contains("stackoverflow")){
         System.out.println("The URL of the Stack Overflow homepage contains 'stackoverflow.'");
     }
     else{
         System.out.println("URLnot verified Testcase01 Fail");
     }
     System.out.println("end Test case: testCase01");
     }
    public void testCase02()throws InterruptedException
    {
         System.out.println("Start Test case: testCase02");
        WebElement searchbar=driver.findElement(By.xpath("//form[@id='search']/div/input"));
        searchbar.sendKeys("Python list comprehension");
        searchbar.sendKeys(Keys.ENTER);
        Thread.sleep(3000);
try {
    

        WebElement phytext=driver.findElement(By.xpath("//main[@id='mainbar']/div[2]/div[1]"));
        String text= phytext.getText();
        //List<WebElement> listphy=driver.findElements(By.xpath("//ul[contains(@class,'js-post-tag-list-wrapper')]/li[1]"));
       // for (WebElement iterablelistphy : listphy) {
         // String questionTitle = iterablelistphy.getText();
       // }
           if(text.contains("python list comprehension")){
             System.out.println(" result related to Python list comprehension");
            }
            else{
                System.out.println(" testcase faill");
            }
            } catch (Exception e) {
    // TODO: handle exception
              System.out.println(" testcase faill with exception");
                 }
        
             System.out.println("end Test case: testCase02");
    }

      public void testCase03()throws InterruptedException
      {
        System.out.println("Start Test case: testCase03");
        try {
       
        WebElement taglink=driver.findElement(By.linkText("Tags"));
        taglink.click();
          WebElement javasc=driver.findElement(By.linkText("javascript"));
          javasc.click();
          WebElement javasctext=driver.findElement(By.xpath("//p[@class='mb24']"));
          String ttxt = javasctext.getText();
          if (ttxt.contains("JavaScript ")) {
            System.out.println("TestCase03: Verify Tag Filtering Functionality");
          }
          else{
             System.out.println("TestCase03: not Verify Tag Filtering Functionality");
          }

        
     
        } catch (Exception e) {
            System.out.println("testcase03  Exception");
            // TODO: handle exception
        }

      }
}

















