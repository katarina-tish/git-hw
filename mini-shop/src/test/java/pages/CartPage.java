package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private final WebDriverWait wait;
    private final By name = By.cssSelector(".item-name");
    private final By removeMug = By.id("remove-mug");
    private final By total = By.id("cart-total");
    private final By empty = By.id("empty-cart");

    public CartPage(WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public String getItemName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(name)).getText();
    }

    public String getTotal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(total)).getText();
    }

    public void removeMug() {
        wait.until(ExpectedConditions.elementToBeClickable(removeMug)).click();
    }

    public String getEmptyMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(empty)).getText();
    }
}
