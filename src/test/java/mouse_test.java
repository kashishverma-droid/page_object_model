package test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.mouse_actions;

public class mouse_test {
    static WebDriver driver = null;

    public static void mousetest() throws InterruptedException {
        driver = new ChromeDriver();
        driver.get("https://java-test-haven.lovable.app/mouse-actions");
        driver.manage().window().maximize();

        mouse_actions ma = new mouse_actions();
        ma.hover(driver);
        ma.selectHover(driver);
        ma.drag_drop(driver);

        driver.quit();
    }
}
