package Tables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class PaginationTable {
    static void main() {
        //Test case: Find and choose products less than 15$
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.navigate().to("https://testautomationpractice.blogspot.com/");

        int numberOfPages = driver.findElements(By.xpath("//ul[@id='pagination']/li/a")).size();
        int numberOfRows = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr")).size();

        System.out.println("Products with prices less than 15$ : ");
        for(int page = 1; page <= numberOfPages; page++){
            if(page>1){
                driver.findElement(By.xpath("//ul[@id='pagination']//a[text()='"+page+"']")).click();
            }
            for(int row = 1; row<=numberOfRows; row++){
                String priceText = driver.findElement(By.xpath("//table[@id='productTable']/tbody/tr["+row+"]/td[3]")).getText().replace("$","");
                if(Double.parseDouble(priceText) < 15.0){
                    driver.findElement(By.xpath("//table[@id='productTable']/tbody//tr["+row+"]//input")).click();
                    System.out.println(driver.findElement(By.xpath("//table[@id='productTable']/tbody//tr["+row+"]//td[2]")).getText());

                }
              }

            }
        }
    }

