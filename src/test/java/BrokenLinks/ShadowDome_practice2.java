package BrokenLinks;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.nio.file.WatchEvent;
import java.time.Duration;

public class ShadowDome_practice2 {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.sreenidhirajakrishnan.com/practice#section-12");

        SearchContext shadowRoot = driver.findElement(By.tagName("practice-shadow-box")).getShadowRoot();
        shadowRoot.findElement(By.cssSelector("div.box>input")).sendKeys("Java");
        shadowRoot.findElement(By.cssSelector("button#shadow-btn")).click();
        System.out.println(shadowRoot.findElement(By.cssSelector("p#shadow-result")).getText());
    }
}
