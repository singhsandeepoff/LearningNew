import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AssignmentAutosuggestiveDropdown {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
//
//        String country = "Ind";
//        String desiredCountry = "India";
//        driver.findElement(By.id("autocomplete")).sendKeys(country);
//
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("li[class='ui-menu-item']")));
//
//        List<WebElement> countryList = driver.findElements(By.cssSelector("li[class='ui-menu-item']"));
//
//        for (int i = 0; i < countryList.size(); i++)
//        {
//            WebElement option = countryList.get(i);
//             if (option.getText().equalsIgnoreCase(desiredCountry))
//             {
//                 option.click();
//             }
//
//        }
//    }
        driver.findElement(By.id("autocomplete")).sendKeys("ind");

        Thread.sleep(2000);

        driver.findElement(By.id("autocomplete")).sendKeys(Keys.DOWN);
        driver.findElement(By.id("autocomplete")).sendKeys(Keys.DOWN);
        System.out.println(driver.findElement(By.id("autocomplete")).getAttribute("value"));
    }
}
