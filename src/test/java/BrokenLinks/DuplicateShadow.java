package BrokenLinks;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DuplicateShadow {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        SearchContext outerShadow = driver.findElement(By.xpath("//div[@id='shadow_host']")).getShadowRoot();
        SearchContext innerShadow = outerShadow.findElement(By.cssSelector("div#nested_shadow_host")).getShadowRoot();
        WebElement toolName = innerShadow.findElement(By.cssSelector("div#nested_shadow_content>div"));
        System.out.println(toolName.getText());
    }
}
