package ReviewSelenium;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class WebDriverMethods {
    static void main(){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com/");

        String pageTitle = driver.getTitle();
        System.out.println(pageTitle);

        String currentUrl = driver.getCurrentUrl();
        System.out.println(currentUrl);

        String sourceCode = driver.getPageSource(); // return sourceCode of webPage
        System.out.println(sourceCode);

        String windowId = driver.getWindowHandle();
        System.out.println("----------------------------------------");
        System.out.println(windowId);

        boolean header = driver.findElement(By.xpath("//a[text()='Data Entry Form']")).isEnabled();
        System.out.println(header);

        boolean h2 = driver.findElement(By.xpath("//h2[text()='Tabs']")).isEnabled();
        System.out.println(h2); // ?Why it return true?

        driver.findElement(By.xpath("//button[@onclick='toggleButton(this)']")).click();
        boolean btnStatus = driver.findElement(By.xpath("//button[@onclick='toggleButton(this)']")).isSelected();
        System.out.println(btnStatus);

        driver.findElement(By.xpath("//input[@class='form-check-input' and @id='male']")).click();
        boolean selectedMale = driver.findElement(By.xpath("//input[@class='form-check-input' and @id='male']")).isSelected();
        System.out.println(selectedMale);

        boolean label = driver.findElement(By.xpath("//label[@for='days']")).isDisplayed();
        System.out.println(label);
        System.out.println( driver.findElement(By.xpath("//label[@for='days']")).getText());

        // //input[@class='gsc-input']
        driver.findElement(By.xpath("//button[text()='New Tab']")).click();
        Set<String> windowIdes = driver.getWindowHandles();
        List<String> ides = new ArrayList<>(windowIdes);

       driver.switchTo().window(ides.get(1));
       driver.findElement(By.xpath("//input[@class='gsc-input']")).sendKeys("Selenium");
       driver.switchTo().newWindow(WindowType.TAB);

       //driver.navigate().back();
        // driver.navigate().forward();
       driver.navigate().refresh();

    }
}
