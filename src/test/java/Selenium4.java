import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Selenium4 {
    public static void main (String [] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://duckduckgo.com/");

       //driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form")).sendKeys("Wikipedia");
        //driver.findElement(By.xpath("/html/body/div[1]/div/div[3]/div[2]/form")).sendKeys(Keys.ENTER);


        Thread.sleep(3000);
        WebElement searchBox = driver.findElement(By.id("id=\"sb_form_q\""));
        searchBox.sendKeys("Wikipedia");
        //searchBox.sendKeys(Keys.ENTER);




    }
}
