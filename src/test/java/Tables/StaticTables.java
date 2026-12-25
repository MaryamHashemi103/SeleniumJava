package Tables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.time.Duration;

public class StaticTables {
    static void main() {
        WebDriver driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");
        int numberOfRows = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
        System.out.println("Number of rows: "+ numberOfRows);

        System.out.println("Names of books:");
        for(int row = 2; row<=numberOfRows; row++){
            System.out.println(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[1]")).getText());
        }

        System.out.println("Books about Java:");
        for(int row = 2; row<=numberOfRows; row++){
            if(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[3]")).getText().equalsIgnoreCase("java")){
                System.out.println(driver.findElement(By.xpath("//table[@name='BookTable']//tr["+row+"]//td[1]")).getText());
            }
        }
    }
}
