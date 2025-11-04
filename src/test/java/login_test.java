package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.login;

import java.time.Duration;

public class login_test {

    private static WebDriver driver = null;

    public static void verifyLogin() {
        driver= new ChromeDriver();
        driver.get("https://java-test-haven.lovable.app/login");
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        login login_obj = new login(driver);


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("username")));
        login_obj.enterUsername("admin");


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
        login_obj.enterPassword("password123");


        wait.until(ExpectedConditions.elementToBeClickable(By.id("login-btn")));
        login_obj.clickLoginButton();


        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'Authentication Successful')]")));
        login_obj.verifyDashboard();


        wait.until(ExpectedConditions.elementToBeClickable(By.id("logout-btn")));
        login_obj.clickLogoutButton();


        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("login-btn")));
        System.out.println("Logout successful and back to login page.");

        driver.quit();
    }
}
