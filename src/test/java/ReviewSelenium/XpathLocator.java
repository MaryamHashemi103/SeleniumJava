package ReviewSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class XpathLocator {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.sreenidhirajakrishnan.com/practice");

       // driver.findElement(By.xpath("/html/body/header/nav/a")).click();
        driver.findElement(By.xpath("//label[@for='check-a']//input")).click();
        driver.findElement(By.xpath("//input[contains(@aria-label,'B')]")).click();
        driver.findElement(By.xpath("//input[starts-with(@id,'check-c')]")).click();

        //Xpath axes
        WebElement labelParent = driver.findElement(By.xpath("//input[@id='radio-2']/parent::label"));
        System.out.println(labelParent.getText());
        driver.findElement(By.xpath("//label[@for='radio-2']/child::input")).click();
        System.out.println(driver.findElement(By.xpath("//label[@for='radio-2']/following-sibling::p")).getText());




    }
}
