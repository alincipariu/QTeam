package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    WebDriver driver;

    By firstName = By.id("first-name");
    By lastName = By.id("last-name");
    By zipCode = By.id("postal-code");
    By continueBtn = By.id("continue");
    By finishBtn = By.id("finish");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isCheckoutPageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(By.id("checkout_info_container")))
                .isDisplayed();
    }

    public void enterCheckoutInfo() {
        driver.findElement(firstName).sendKeys("Ion");
        driver.findElement(lastName).sendKeys("Popescu");
        driver.findElement(zipCode).sendKeys("12345");
        driver.findElement(continueBtn).click();
    }

    public void finishOrder() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(finishBtn)).click();
    }
}