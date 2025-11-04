package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.alerts_popups;

public class alert_popup_test {
    private static WebDriver driver = null;

    public static void handleAlerts() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://java-test-haven.lovable.app/alerts");

        alerts_popups alerts = new alerts_popups();

        alerts.alertBtn(driver);
        alerts.confirmBtn(driver);
        alerts.promptBtn(driver);
        alerts.openModal(driver);
        alerts.closeModal(driver);

        driver.quit();

    }
}
