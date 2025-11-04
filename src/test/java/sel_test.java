package test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.file_upload;

import java.time.Duration;

public class sel_test {
    private static WebDriver driver=null;

    public static void web_test(){
        driver= new ChromeDriver();
        driver.get("https://java-test-haven.lovable.app/file-upload");
        driver.manage().window().maximize();

        file_upload.file_choose(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

        file_upload.file_upload(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

        file_upload.doc_download(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

        file_upload.txt_download(driver);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

        driver.quit();


    }
}
