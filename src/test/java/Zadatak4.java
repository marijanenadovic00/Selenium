import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak4 {
    public static void main (String [] args) throws InterruptedException {

        //Zadatak 4
//Otici na neki pretrazivac
//Zatim ukucati "Wikipedia" u polje za pretragu
//Odraditi pretragu i otvoriti stranicu
//Na stranici Wikipedia pretraziti "Nikola Tesla"

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://duckduckgo.com/");

        WebElement searchBox = driver.findElement(By.id("searchbox_input"));
        searchBox.sendKeys("Wikipedia");
        searchBox.sendKeys(Keys.ENTER);

        WebElement wikipediaLink = driver.findElement(By.cssSelector("a[data-testid='result-extras-url-link']"));
        wikipediaLink.click();
        Thread.sleep(3000);
        WebElement searchWikipedia = driver.findElement(By.id("searchInput"));
        searchWikipedia.sendKeys("Nikola Tesla");
        searchWikipedia.sendKeys(Keys.ENTER);


    }
}
