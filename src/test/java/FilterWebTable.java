import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;
import java.util.stream.Collectors;

public class FilterWebTable {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
        driver.findElement(By.id("search-field")).sendKeys("Rice");

        List<WebElement> veggies = driver.findElements(By.cssSelector("tr td:nth-child(1)"));
        // 1 result

        List<WebElement> filteredList = veggies.stream()
                .filter(veggie -> veggie.getText().contains("Rice"))
                .collect(Collectors.toList());
        //1 result
        Assert.assertEquals(veggies.size(), filteredList.size());
        driver.quit();

    }
}
