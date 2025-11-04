package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class alerts_popups {

    public void alertBtn(WebDriver driver) {
        WebElement element = driver.findElement(By.id("alert-btn"));
        element.click();

        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    public void confirmBtn(WebDriver driver) {
        WebElement element = driver.findElement(By.id("confirm-btn"));
        element.click();

        Alert confirmAlert = driver.switchTo().alert();
        confirmAlert.accept();
    }

    public void promptBtn(WebDriver driver) {
        WebElement element = driver.findElement(By.id("prompt-btn"));
        element.click();

        Alert promptAlert = driver.switchTo().alert();
        promptAlert.sendKeys("kashish");
        promptAlert.accept();
    }

    public void openModal(WebDriver driver) {
        WebElement modalButton = driver.findElement(By.id("open-modal-btn"));
        modalButton.click();

        WebElement modal = driver.findElement(By.id("modal"));
        modal.isDisplayed();
    }

    public void closeModal(WebDriver driver) {
        WebElement modal = driver.findElement(By.id("modal"));
        if (modal.isDisplayed()) {
            WebElement closeBtn = driver.findElement(By.id("modal-close-btn"));
            closeBtn.click();
        }
    }
}
