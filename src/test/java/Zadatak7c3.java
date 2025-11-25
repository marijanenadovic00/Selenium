import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Zadatak7c3 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

    }

    @BeforeMethod
    public void pageSetUp(){

        driver.navigate().to("https://practicetestautomation.com");

        WebElement PracticeButton = driver.findElement(By.id("menu-item-20"));
        PracticeButton.click();

        WebElement LoginPage = driver.findElement(By.linkText("Test Login Page"));
        LoginPage.click();

    }

    @Test
        public void LogOutButton () {


            String validUsername = "student";
            String validPassword = "Password123";
            WebElement usernameFiled = driver.findElement(By.id("username"));
            WebElement passwordFiled = driver.findElement(By.id("password"));
            WebElement SubmitButton = driver.findElement(By.id("submit"));
            usernameFiled.clear();
            usernameFiled.sendKeys(validUsername);
            passwordFiled.clear();
            passwordFiled.sendKeys(validPassword);
            SubmitButton.click();

            WebElement LogoutButton = driver.findElement(By.cssSelector(".wp-block-button.aligncenter.is-style-fill"));
            LogoutButton.click();

        }

        @AfterClass
    public void close(){
        driver.close();
        }
    }


