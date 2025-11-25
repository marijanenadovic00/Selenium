import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak3 {
    public static void main (String [] args) throws InterruptedException {

        //Zadatak 3
//Otici na neki pretrazivac
//Zatim ukucati "Wikipedia" u polje za pretragu
//Odraditi pretragu i otvoriti stranicu
//Na stranici Wikipedia pretraziti "Nikola Tesla"

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://duckduckgo.com/");

        
        Thread.sleep(3000);
       driver.findElement(By.xpath("//*[@id=\"searchbox_input\"]")).
               sendKeys("Wikipedia");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"searchbox_input\"]")).
                sendKeys(Keys.ENTER);
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"r1-0\"]/div[3]/h2/a/span")).
                click();


        Thread.sleep(1000);
        ArrayList<String> tabList = new ArrayList<>(driver.getWindowHandles());
        System.out.println("1 " + tabList.size());
        driver.switchTo().window(tabList.get(1));
        Thread.sleep(5000);
        driver.findElement(By.xpath("//*[@id=\"searchInput\"]")).sendKeys("Nikola Tesla");
        Thread.sleep(3000);
        driver.findElement(By.xpath("//*[@id=\"search-form\"]/fieldset/button/i")).click();






    }
}
