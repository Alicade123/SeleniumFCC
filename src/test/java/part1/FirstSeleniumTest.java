package part1;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.support.events.EventFiringDecorator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import javax.xml.transform.Result;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.Duration;
import java.util.List;
import java.util.Set;

public class FirstSeleniumTest {
    WebDriver driver; //WebDriver Interface: Control browser and help to find the elements
//Test NG Annotation : The way to run this code before the class run.
@BeforeClass
public void setUp(){
    System.setProperty("webdriver.chrome.driver", "resources/chromedriver.exe");
//driver = new ChromeDriver( ); // instantiate the created object
  //driver = new ChromeDriver(ChromeOptionsExtras());
  WebDriver driverMain = new ChromeDriver();
  EventReporter eventReporter = new EventReporter();
    driver = new EventFiringDecorator(eventReporter).decorate(driverMain);
driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    setCookies();
driver.manage().window().maximize();

}

@Test
    public void testLoggingIntoApplication()  {

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.name("username")));
     var username = driver.findElement(By.name("username")); //1st way to get Elements
     username.sendKeys("Admin");
     var password = driver.findElement(By.name("password"));//2nd way to get Elements
     password.sendKeys("admin123");
     driver.findElement(By.tagName("button")).click();//3rd way to get Elements

    wait.until(ExpectedConditions.numberOfElementsToBe(By.tagName("h6"), 1));
     String actualResults = driver.findElement(By.tagName("h6")).getText();
     String expectedResults ="Dashboard";

     Assert.assertEquals(actualResults,expectedResults);

}


public void takingScreenShot() throws IOException {
    var Camera = (TakesScreenshot)driver;
    File file = Camera.getScreenshotAs(OutputType.FILE);
    Files.move(file.toPath(), new File("resources/screenshot/test.png").toPath());
}

    @AfterClass //cleanup our test and operate like post condition
    public void tearDown(){
//    driver.quit(); // closes every window and quit the driver
//    driver.close(); // closes only the running window
    }

    public ChromeOptions ChromeOptionsExtras(){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        return options;
    }
    public void setCookies(){
        Cookie cookie = new Cookie.Builder("Alicade", "12345")
                .domain("opensource-demo.orangehrmlive.com")
                .build();
        Set<Cookie> listCookies = driver.manage().getCookies();
        for(Cookie cookie1 : listCookies){
            System.out.println(cookie.getName());
        }

        driver.manage().addCookie(cookie);
    }
}
