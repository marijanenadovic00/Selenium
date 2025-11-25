import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak7a {
    public static void main(String[] args) throws InterruptedException {

        // Zadatak 7
// Napisati automatske testove za log in funkcionalnost na aplikaciji https://practicetestautomation.com
// Svaki test case pisati u posebnoj klasi (Zadatak7A, Zadatak7B, ...). Napisati da li korisnik moze da se izloguje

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

        String expectedURL= "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(),expectedURL);

        String expectedPageHeader = "Test login";
        WebElement pageHeader = driver.findElement(By.linkText("Test login"));
        String actualPageHeader = pageHeader.getText();
        Assert.assertEquals(actualPageHeader,expectedPageHeader);













    }
}
