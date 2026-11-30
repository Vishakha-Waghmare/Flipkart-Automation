package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
WebDriver driver;
WebDriverWait wait;

public Wrappers(WebDriver driver) {
    this.driver = driver;
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
}

public void openWebsite() {
    driver.get("https://www.flipkart.com/");
}
public void closePopup() {
    try {
        WebElement closeButton = waitForElement(
            By.xpath("//span[@class='b3wTlE']")
        );

        if (closeButton != null) {
            clickElement(closeButton);
        }
    } catch (Exception e) {
        System.out.println("Popup handling: " + e.getMessage());
    }
}
public WebElement waitForElement(By locator) {
    try {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    } catch (Exception e) {
        System.out.println("Element not found: " + e.getMessage());
        return null;
    }   
}

public void clickElement(WebElement element) {
    try {
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    } catch (Exception e) {
        System.out.println("Unable to click element: " + e.getMessage());
    }
    
}

public void sendInput(WebElement element, String input) {
    try {
    element.clear();
    element.sendKeys(input);
    } catch (Exception e) {
        System.out.println("Unable to send input: " + e.getMessage());
    } 
}

public String getText(WebElement element) {
    return element.getText();
}

public int verifyRating(double expectedRating) {
    int count = 0;
    try {
        List<WebElement> ratings = driver.findElements(
            By.xpath("//span[contains(@id,'productRating')]//div")
        );

        for (WebElement ratingElement : ratings) {
            double rating = Double.parseDouble(ratingElement.getText());
            if (rating <= expectedRating) {
                count++;
            }
        }

    } catch (Exception e) {
        System.out.println("Unable to verify ratings: " + e.getMessage());
    }

    return count;
}

public boolean verifyDiscount(int expectedDiscount) {
    try {
        List<WebElement> products = driver.findElements(
            By.xpath("//div[contains(@class,'jIjQ8S')]"));

        if (products.isEmpty()) {
            return false;
        }
        System.out.println("Total products found: " + products.size());
        int count = 0;
        for (WebElement product : products) {
            String title = product.findElement(
                By.xpath(".//div[contains(@class,'RG5Slk')]")).getText();

            List<WebElement> discountElements = product.findElements(
                By.xpath(".//div[contains(@class,'HQe8jr')]//span"));

            if (!discountElements.isEmpty()) {
                String discountText = discountElements.get(0).getText();

                int discount = Integer.parseInt(
                    discountText.replaceAll("[^0-9]", "")
                );

                if (discount > expectedDiscount) {
                    System.out.println("Product: " + title);
                    System.out.println("Discount: " + discount + "%");
                    count++;
                }
            }
        }
        System.out.println("Total products with discount above "+ expectedDiscount + "%: " + count);

        return true;

    } catch (Exception e) {
        System.out.println("Unable to verify discount: " + e.getMessage());
        return false;
    }
}

public void scrollPage() {
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("window.scrollBy(0, 500)");
}
 
}
