package ReviewSelenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CssSelector_practice {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.sreenidhirajakrishnan.com/practice");

        driver.findElement(By.cssSelector("input#text-input[data-testid='text-input']")).sendKeys("Sayed Ali joonam");
        driver.findElement(By.cssSelector("input[id^='password']")).sendKeys("Basir123");
        driver.findElement(By.cssSelector("form#basic-form>input#email-input")).sendKeys("Alimaryam123@gmail.com");
        driver.findElement(By.cssSelector("input#phone-input:nth-child(4)")).sendKeys("02134658");
        driver.findElement(By.cssSelector("textarea[name='bio']")).sendKeys("I am a skillfully engineer.");
        driver.findElement(By.cssSelector("button#form-submit")).click();







    }



}



