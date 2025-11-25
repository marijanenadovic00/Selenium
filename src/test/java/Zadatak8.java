import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class Zadatak8 {
    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
            public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
        driver.manage().window().maximize();
    }

    @BeforeMethod
    public void pageSetUp(){
        driver.navigate().to("https://demoqa.com/");
    }

    @Test
    public void addCredentialsToWebTable(){

        WebElement ElementsButton = driver.findElement(By.className("card-body"));
        ElementsButton.click();

//        WebElement element = driver.findElement(By.className("card-body"));
//
//        JavascriptExecutor js = (JavascriptExecutor) driver;
//        js.executeScript("arguments[0].scrollIntoView(true); ",element);

        WebElement WebTablesButton = driver.findElement(By.id("item-3"));
        WebTablesButton.click();

        WebElement addButton = driver.findElement(By.id("addNewRecordButton"));
        addButton.click();

        WebElement firstNameFiled = driver.findElement(By.id("firstName"));
        WebElement lastNameFiled = driver.findElement(By.id("lastName"));
        WebElement emailFiled = driver.findElement(By.id("userEmail"));
        WebElement ageFiled = driver.findElement(By.id("age"));
        WebElement salaryFiled = driver.findElement(By.id("salary"));
        WebElement departmentFiled = driver.findElement(By.id("department"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        firstNameFiled.clear();
        firstNameFiled.sendKeys("Marija");
        lastNameFiled.clear();
        lastNameFiled.sendKeys("Nenadovic");
        emailFiled.clear();
        emailFiled.sendKeys("marija@nenadovic123.com");
        ageFiled.clear();
        ageFiled.sendKeys("25");
        salaryFiled.clear();
        salaryFiled.sendKeys("500");
        departmentFiled.clear();
        departmentFiled.sendKeys("QA");
        submitButton.click();


    }


}
