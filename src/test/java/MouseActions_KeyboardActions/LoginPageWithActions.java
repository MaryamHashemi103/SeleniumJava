package MouseActions_KeyboardActions;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class LoginPageWithActions {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.navigate().to("https://practicesoftwaretesting.com/");

        //Open the login page
        Actions action = new Actions(driver);
        WebElement signInBtn = driver.findElement(By.xpath("//a[@data-test='nav-sign-in']"));
        action.moveToElement(signInBtn).click().perform();

        //Enter the information
        //email: customer3@practicesoftwaretesting.com
        //password: pass123
        WebElement emailField = driver.findElement(By.xpath("//input[@id='email']"));
        action.moveToElement(emailField).click().sendKeys("customer3@practicesoftwaretesting.com").perform();
        action.sendKeys(Keys.TAB).sendKeys("pass123").sendKeys(Keys.TAB).sendKeys(Keys.TAB).click().perform();





    }
}
