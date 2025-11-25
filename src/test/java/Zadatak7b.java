import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak7b {
    public static void main (String [] args){

        //Neispravni kredentcijali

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
