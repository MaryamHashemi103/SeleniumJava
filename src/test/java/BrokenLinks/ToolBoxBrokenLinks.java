package BrokenLinks;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;


import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class ToolBoxBrokenLinks {
    static void main(){
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait waite = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");

        List<WebElement> links = driver.findElements(By.tagName("a"));
        for(WebElement link:links){
            String hrefValue = link.getAttribute("href");
            if(hrefValue == null || hrefValue.isEmpty()){
                System.out.println("href attribiute is null or empty!");
                continue;
            }
            try{
                URL urlLink = new URL(hrefValue);
                HttpURLConnection connection = (HttpURLConnection) urlLink.openConnection();
                connection.connect();

                if(connection.getResponseCode() >=400) System.out.println(hrefValue+" ----->> is a broken link!");
                else System.out.println(hrefValue+" ------>> is not broken link");

            }catch (Exception e){
                System.out.println(e.getMessage());
            }

        }
    }
}
