import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Zadatak7b2 {
    WebDriver driver;
    WebDriverWait wait;


    @BeforeClass
    public void setUp(){
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver,Duration.ofSeconds(15));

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
    public void wrongCredentials(){

        String invalidUsername = "student123";
        String invalidPassword = "Password1234";
        WebElement usernameFiled= driver.findElement(By.id("username"));
        WebElement passwordFiled = driver.findElement(By.id("password"));
        WebElement SubmitButton = driver.findElement(By.id("submit"));
        usernameFiled.clear();
        usernameFiled.sendKeys(invalidUsername);
        passwordFiled.clear();
        passwordFiled.sendKeys(invalidPassword);
        SubmitButton.click();


        WebElement errorMessage= driver.findElement(By.className("show"));
        System.out.println(errorMessage.getText());
        Assert.assertFalse(errorMessage.getText().contains("invalidUsername"));

    }


}
