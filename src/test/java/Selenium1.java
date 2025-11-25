import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chromium.ChromiumDriver;

public class Selenium1 {
    public static void main (String [] args){

        WebDriverManager.chromedriver().setup();
        //U ovoj komandi postavljam driver

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://www.google.com");
        System.out.println("TRENUTNI URL");
        System.out.println(driver.getCurrentUrl());

        driver.navigate().to("https://www.youtube.com");
        driver.navigate().to("https://www.youtube.com");
        System.out.println("TRENUTNI URL");
        System.out.println(driver.getCurrentUrl());

        driver.navigate().forward();
        driver.navigate().refresh();


        driver.get("https://www.google.com");






    }


}
