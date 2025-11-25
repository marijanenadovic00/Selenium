import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak6a {
    public static void main (String [] args){


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.navigate().to("https://wordpress.com");

        Cookie cookie = new Cookie("wordpress_logged_in","marijanenadovic00%7C1858364639%7CRCptSxytLlQYb5Kr5b4u61k2JiQvxDTLinGwsHXbe2b%7C31294376474f4a7f08ed751a70bc566152876e818a9162e87a12359e8b06c119");
        driver.manage().addCookie(cookie);
        driver.navigate().refresh();

    }

}
