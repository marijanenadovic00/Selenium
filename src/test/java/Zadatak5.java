import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak5 {
    public static void main (String [] args) throws InterruptedException {

        //Zadatak 5
//Na linku https://practicetestautomation.com/ otici do login stranice, uradite log in i dodajte asertacije

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://practicetestautomation.com");

        WebElement PracticeKlik = driver.findElement(By.id("menu-item-20"));
        PracticeKlik.click();

        Thread.sleep(3000);
        WebElement LoginPage = driver.findElement(By.linkText("Test Login Page"));
        LoginPage.click();

        Thread.sleep(1000);
        WebElement Username = driver.findElement(By.id("username"));
        Username.sendKeys("student");
        WebElement Password = driver.findElement(By.id("password"));
        Password.sendKeys("Password123");

        WebElement Submit = driver.findElement(By.id("submit"));
        Submit.click();

        WebElement pageImage = driver.findElement(By.className("custom-logo"));
        Assert.assertTrue(pageImage.isDisplayed());

        String expectedURL= "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(driver.getCurrentUrl(),expectedURL);

        String expectedPostTitle = "PRACTICE";
        WebElement postTitle = driver.findElement(By.id("menu-item-20"));
        String actualPostTitle=postTitle.getText();
        Assert.assertEquals(actualPostTitle,expectedPostTitle);









    }
}
