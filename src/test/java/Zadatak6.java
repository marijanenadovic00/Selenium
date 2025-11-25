import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak6 {
    public static void main(String [] args) throws InterruptedException {

        //Logovanje na WordPress

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com");

        String validUsername = "marijanenadovic00";
        String validPassword = "m@R!j@0902";

        Thread.sleep(3000);
        WebElement LoginButton = driver.findElement(By.linkText("Log in"));
        LoginButton.click();

        Thread.sleep(3000);
        WebElement UsernameFiled = driver.findElement(By.id("usernameOrEmail"));
        UsernameFiled.clear();
        UsernameFiled.sendKeys(validUsername);

        WebElement ContinueButton = driver.findElement(By.className("login__form-action"));
        ContinueButton.click();

        Thread.sleep(3000);
        WebElement PasswordFiled = driver.findElement(By.id("password"));
        PasswordFiled.clear();
        PasswordFiled.sendKeys(validPassword);

        Thread.sleep(3000);
        WebElement LoginButton1 = driver.findElement(By.cssSelector(".components-button.is-next-40px-default-size.is-primary"));
        LoginButton1.click();

        //Asertacija:

        String expectedURL = "https://wordpress.com/log-in/";
        String actualURL = driver.getCurrentUrl();
        Assert.assertEquals(actualURL,expectedURL);

        String expectedPageHeader = "Sites";
        WebElement pageHeader = driver.findElement(By.className("hosting-dashboard-layout__header-title"));




    }

}
