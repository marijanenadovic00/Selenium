import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Selenium7 {
    public static void main (String [] args){


        //https://demoqa.com/

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://demoqa.com/");

        //WebElement elementsButton = driver.findElement(By.className("card-body"));
        //elementsButton.click();

        List<WebElement>listOfButtons = driver.findElements(By.className("card-body"));
        for (int i =0; i <listOfButtons.size();i++){
            if (listOfButtons.get(i).getText().equals("Widgets")){
                listOfButtons.get(i).click();
                break;
            }
        }


    }
}
