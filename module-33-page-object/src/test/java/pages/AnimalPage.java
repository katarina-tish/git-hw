package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AnimalPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By animalSelect = By.id("animal");
    private final By eatButton = By.id("eat");
    private final By soundButton = By.id("sound");
    private final By playButton = By.id("play");
    private final By resultText = By.id("result");

    public AnimalPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    public void open(String url) {
        driver.get(url);
        wait.until(ExpectedConditions.visibilityOfElementLocated(animalSelect));
    }

    public void selectAnimal(String animal) {
        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(animalSelect));
        new Select(element).selectByValue(animal);
    }

    public void eat() {
        clickAction(eatButton);
    }

    public void makeSound() {
        clickAction(soundButton);
    }

    public void play() {
        clickAction(playButton);
    }

    private void clickAction(By button) {
        WebElement oldResult = driver.findElement(resultText);
        wait.until(ExpectedConditions.elementToBeClickable(button)).click();
        wait.until(ExpectedConditions.stalenessOf(oldResult));
    }

    public String getResult() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(resultText)).getText();
    }
}
