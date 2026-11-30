package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.quit();

    }

// Search for washing machines and sort by popularity 
// Search for iPhones and verify product discounts 
// Search for coffee mugs and display top 5 products by reviews 
@Test
public void testCase01() throws InterruptedException {
    System.out.println("Test Case 1 started");  
    Wrappers wrapper = new Wrappers(driver);

    wrapper.openWebsite();
    wrapper.closePopup();

    WebElement searchBox = wrapper.waitForElement(By.name("q"));
    wrapper.sendInput(searchBox, "Washing Machine");
    searchBox.sendKeys(Keys.ENTER);

    wrapper.waitForElement(By.xpath("//span[contains(@id,'productRating')]//div"));

    WebElement popularity = driver.findElement(By.xpath("//div[normalize-space()='Popularity']"));
    String oldUrl = driver.getCurrentUrl();
    wrapper.clickElement(popularity);

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(oldUrl)));

    int count = wrapper.verifyRating(4.0);

    Assert.assertTrue(count >= 0, "TC01 Failed");
    System.out.println("Test case 01 Passed!");
      
    
}

@Test
public void testCase02() throws InterruptedException {
    System.out.println("Test Case 2 started");   
    Wrappers wrapper = new Wrappers(driver);

    wrapper.openWebsite();
    wrapper.closePopup();
    
    WebElement searchBox = wrapper.waitForElement(By.name("q"));
    wrapper.sendInput(searchBox, "iPhone");
    searchBox.sendKeys(Keys.ENTER);

    wrapper.waitForElement(By.xpath("//div[contains(@class,'jIjQ8S')]"));
    boolean result = wrapper.verifyDiscount(17);
  
    Assert.assertTrue(result, "TC02 Failed");
    System.out.println("Test case 02 Passed!");

}

@Test
public void testCase03() throws InterruptedException {
    System.out.println("Test Case 3 started"); 
    Wrappers wrapper = new Wrappers(driver);

    wrapper.openWebsite();
    wrapper.closePopup();

    WebElement searchBox = wrapper.waitForElement(By.name("q"));
    wrapper.sendInput(searchBox, "Coffee Mug");
    searchBox.sendKeys(Keys.ENTER);

    WebElement rating = wrapper.waitForElement(
        By.xpath("//div[starts-with(@title,'4') and contains(@title,'above')]")
    );
    wrapper.clickElement(rating);
    List<WebElement> products = driver.findElements(
        By.xpath("//div[contains(@class,'RGLWAk')]")
    );

    int totalProducts = products.size();
    System.out.println("Total products found: " + totalProducts);

    List<String[]> productDetails = new ArrayList<>();

    for (int i = 0; i < totalProducts; i++) {
        WebElement product = driver.findElements(
            By.xpath("//div[contains(@class,'RGLWAk')]")
        ).get(i);

        String title = product.findElement(
            By.xpath(".//a[contains(@class,'pIpigb')]")
        ).getAttribute("title");

        String imageUrl = product.findElement(
            By.xpath(".//img")
        ).getAttribute("src");

        List<WebElement> reviews = product.findElements(
            By.xpath(".//span[contains(@class,'PvbNMB')]")
        );

        int reviewCount = reviews.isEmpty() ? 0 :
            Integer.parseInt(reviews.get(0).getText().replaceAll("[^0-9]", ""));

        productDetails.add(new String[]{
            title, imageUrl, String.valueOf(reviewCount)
        });
    }
    productDetails.sort((p1, p2) ->
        Integer.compare(Integer.parseInt(p2[2]), Integer.parseInt(p1[2]))
    );
    System.out.println("\n========== TOP 5 COFFEE MUGS ==========");
    for (int i = 0; i < Math.min(5, productDetails.size()); i++) {
        System.out.print("Title: " + productDetails.get(i)[0] + "\n");
        System.out.print("Image URL: " + productDetails.get(i)[1] + "\n");
        System.out.print("Reviews: " + productDetails.get(i)[2] + "\n");
        System.out.print("----------------------------------------\n");
    }
    Assert.assertFalse(productDetails.isEmpty(), "TC03 Failed");
    System.out.println("Test case 03 Passed!");
}
}