package baseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class basetest {

    protected WebDriver driver;

    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://java-test-haven.lovable.app/login");
    }

    public void tearDown() {
        driver.quit();
    }
}
