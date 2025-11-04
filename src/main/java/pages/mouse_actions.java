package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import javax.swing.*;

public class mouse_actions {
    private static WebElement element=null;
    Actions action=null;
    public void hover(WebDriver driver){
        element=driver.findElement(By.xpath("//*[@id=\"hover-menu-1\"]/button"));
        action=new Actions(driver);
        action.moveToElement(element).perform();
    }

    public void selectHover(WebDriver driver){
        element=driver.findElement(By.xpath("//*[@id=\"menu-item-2\"]"));
        action=new Actions(driver);
        action.moveToElement(element).click().perform();

    }


    public void drag_drop(WebDriver driver) throws InterruptedException {
        WebElement drag = driver.findElement(By.id("draggable-element"));
        WebElement drop = driver.findElement(By.id("drop-zone"));
        action = new Actions(driver);
        action.dragAndDrop(drag, drop).perform();
        Thread.sleep(1000);
    }


}
