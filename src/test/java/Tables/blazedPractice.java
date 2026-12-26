package Tables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class blazedPractice {
    static void main() {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://blazedemo.com/");

        driver.findElement(By.xpath("//select[@class='form-inline' and @name='fromPort']/option[text()='Boston']")).click();
        driver.findElement(By.xpath("//select[@class='form-inline' and @name='toPort']/option[text()='New York']")).click();
        driver.findElement(By.xpath("//input[@class='btn btn-primary']")).click();

        //driver.findElement(By.xpath("//table[@class='table']/tbody//tr[2]//td[6]")
        int numberOfRows = driver.findElements(By.xpath("//table[@class='table']/tbody//tr")).size();
        String lowestPriceText = driver.findElement(By.xpath("//table[@class='table']/tbody//tr[1]//td[6]")).getText();
        double lowestPrice =Double.parseDouble(lowestPriceText.replace("$","").trim());
        int lowestPriceRow = 1;

        for(int row = 1; row<=numberOfRows; row++){
            String currentPriceText = driver.findElement(By.xpath("//table[@class='table']/tbody//tr["+row+"]//td[6]")).getText();
            double currentPrice = Double.parseDouble(currentPriceText.replace("$", "").trim());
            if(lowestPrice > currentPrice){
                lowestPrice = currentPrice;
                lowestPriceRow = row;
            }
        }
        System.out.println("Lowest cost flight: -------------------------------------");
        System.out.println("Flight Number: "+driver.findElement(By.xpath("//table[@class='table']/tbody//tr["+lowestPriceRow+"]//td[2]")).getText());
        System.out.println("Airline Name: "+driver.findElement(By.xpath("//table[@class='table']/tbody//tr["+lowestPriceRow+"]//td[3]")).getText());
        System.out.println("Flight price: "+ lowestPrice);

        driver.findElement(By.xpath("//table[@class='table']/tbody//tr["+lowestPriceRow+"]//input")).click();

        System.out.println("-------------------------------------------------------");
        String expectedHeader = "Your flight from TLV to SFO has been reserved.";
        boolean actualHeader = driver.findElement(By.xpath("//h2")).getText().equalsIgnoreCase(expectedHeader);
        if(actualHeader) System.out.println("Header test passed.");
        else System.out.println("Header test failed!");

        String para = driver.findElement(By.xpath("//p[text()='Price: 400']")).getText().replaceAll("\\D+", "").trim();
        System.out.println(para);
    }
}
