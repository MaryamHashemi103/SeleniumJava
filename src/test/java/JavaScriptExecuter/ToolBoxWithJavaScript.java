package JavaScriptExecuter;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ToolBoxWithJavaScript {
    static void main() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://practicesoftwaretesting.com/");

        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
        JavascriptExecutor javaExecutor = (JavascriptExecutor)driver;
        WebElement search = driver.findElement(By.xpath("//input[@id='search-query']"));
        WebElement searchBtn = driver.findElement(By.xpath("//button[@class='btn btn-secondary']"));
        WebElement warningBtn = driver.findElement(By.xpath("//button[@class='btn btn-warning']"));
        WebElement clawHammer = driver.findElement(By.xpath("//a[@class='card'][5]"));
        Actions action = new Actions(driver);

        // tag has not 'value' attribute so we use from sendKeys() directly
        //javaExecutor.executeScript("arguments[0].setAttribute('value','Pliers')", search);
        search.sendKeys("Pliers");
        javaExecutor.executeScript("arguments[0].click()", searchBtn);
        javaExecutor.executeScript("arguments[0].click()", warningBtn);
        search.sendKeys("hammer");
        javaExecutor.executeScript("arguments[0].click()", searchBtn);
        javaExecutor.executeScript("arguments[0].click()", clawHammer);
        WebElement numberOfProduct = driver.findElement(By.xpath("//button[@id='btn-increase-quantity' and @aria-label='Increase quantity']"));
        action.doubleClick(numberOfProduct).perform();

        //Verifying tableData in clawHammer page
        int numberTableRows = driver.findElements(By.xpath("//table[@class='table table-striped specs-table']/tbody//tr")).size();
        int numberTableColumn = driver.findElements(By.xpath("//table[@class='table table-striped specs-table']/tbody//tr[1]//td")).size();
        for(int row=1; row<=numberTableRows; row++){
            for(int column=1; column<=numberTableColumn; column++){
                System.out.print(driver.findElement(By.xpath("//table[@class='table table-striped specs-table']/tbody//tr["+row+"]//td["+column+"]")).getText()+ "   ");
            }
            System.out.println();
        }

        //Add the product to your card
        WebElement addBtn = driver.findElement(By.xpath("//button[@id='btn-add-to-cart']"));
        javaExecutor.executeScript("arguments[0].click()", addBtn);

        //Go back to homePage and refresh it
        driver.navigate().back();

        //Check out products
        WebElement myCart = driver.findElement(By.xpath("//a[@aria-label='cart']"));
        javaExecutor.executeScript("arguments[0].click()", myCart);
        WebElement checkOutBtn = driver.findElement(By.xpath("//button[@data-test='proceed-1']"));
        javaExecutor.executeScript("arguments[0].click()",checkOutBtn);
        WebElement emailInput = driver.findElement(By.xpath("//input[@id='email']"));
        emailInput.sendKeys("customer3@practicesoftwaretesting.com");
        action.keyDown(Keys.TAB).sendKeys("pass123").keyDown(Keys.TAB).doubleClick().perform();
        Thread.sleep(10000);
        WebElement continueBtn = driver.findElement(By.xpath("//button[@data-test='proceed-2']"));
        javaExecutor.executeScript("arguments[0].click()", continueBtn);
        // The login button doesn't work correctly and it takes too long time to loading   >  ^
        //                                                                                ------

    }
}
