package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.io.File;

public class file_upload {
    private static WebElement element = null;


    public static WebElement file_choose(WebDriver driver) {
        element = driver.findElement(By.cssSelector("input[type='file']"));
        element.sendKeys("C:\\Users\\kashish.verma\\Desktop\\selenium.png");
        System.out.println("file was uploaded");
        return element;
    }

    public static void file_upload(WebDriver driver){
        driver.findElement(By.id("upload-btn")).click();
        System.out.println("button was pressed");
    }

    //file download
    public static void txt_download(WebDriver driver){
        driver.findElement(By.id("download-txt-btn")).click();
        System.out.println("txt file downloaded");
    }

    public static void doc_download(WebDriver driver){
        driver.findElement(By.id("download-doc-btn")).click();
        System.out.println("doc file downloaded");
    }



}
