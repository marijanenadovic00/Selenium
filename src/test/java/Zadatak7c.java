import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Zadatak7c {
    public static void main (String [] args) throws InterruptedException {

        //Logout dugme

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com");

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
        WebElement PracticeButton = driver.findElement(By.id("menu-item-20"));
        PracticeButton.click();

        WebElement LoginPage = driver.findElement(By.linkText("Test Login Page"));
        LoginPage.click();

        String validUsername = "student";
        String validPassword = "Password123";
        WebElement usernameFiled= driver.findElement(By.id("username"));
        WebElement passwordFiled = driver.findElement(By.id("password"));
        WebElement SubmitButton = driver.findElement(By.id("submit"));
        usernameFiled.clear();
        usernameFiled.sendKeys(validUsername);
        passwordFiled.clear();
        passwordFiled.sendKeys(validPassword);
        SubmitButton.click();

        Thread.sleep(1000);
        WebElement LogoutButton = driver.findElement(By.cssSelector(".wp-block-button.aligncenter.is-style-fill"));
        LogoutButton.click();

    }
}
