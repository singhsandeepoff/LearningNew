import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class ExplicitWait {
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));

        //expected array
        String[] vegetables = {"Brocolli", "Cucumber", "Beetroot", "Tomato", "Mushroom"};
        driver.get("https://rahulshettyacademy.com/seleniumPractise/");
        Thread.sleep(3000);
        addItems(driver, vegetables);

        driver.findElement(By.cssSelector("img[alt='Cart']")).click();
        driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class='promoWrapper'] input.promoCode")));

        driver.findElement(By.cssSelector("div[class='promoWrapper'] input.promoCode")).sendKeys("rahulshettyacademy");
        driver.findElement(By.cssSelector("button.promoBtn")).click();

        // explicit wait
        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));

        System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());

        driver.findElement(By.xpath("//button[contains(text(),'Place Order')]")).click();

        WebElement staticDropdown = driver.findElement(By.cssSelector("div[class='wrapperTwo'] Select"));
        Select dropdown = new Select(staticDropdown);

        dropdown.selectByValue("India");
        System.out.println(dropdown.getFirstSelectedOption().getText());

        driver.findElement(By.cssSelector("div[class='wrapperTwo'] button")).click();
        String alertText = driver.findElement(By.cssSelector("span[class='errorAlert']")).getText();
        System.out.println(alertText);

        driver.findElement(By.cssSelector("input[class='chkAgree']")).click();
        System.out.println(driver.findElement(By.cssSelector("input[class='chkAgree']")).isSelected());

        driver.findElement(By.cssSelector("div[class='wrapperTwo'] button")).click();

        // driver.close();
        // ImplicitWait w = new ImplicitWait(); - needed if the method is not static
    }

    public static void addItems(WebDriver driver, String[] vegetables) {
        List<WebElement> veg = driver.findElements(By.cssSelector("h4.product-name"));
        int j = 0;

        for (int i = 0; i < veg.size(); i++) {
            //Brocolli - 1 Kg

            String[] name = veg.get(i).getText().split("-");
            // name[0] = Brocolli
            String formattedName = name[0].trim();

            //check whether the name is present in the array or not
            //convert array into array list for easy search

            List vegetableList = Arrays.asList(vegetables);

            if (vegetableList.contains(formattedName)) {
                j++;
                //click on add to cart
                driver.findElements(By.cssSelector("div[class='product-action']")).get(i).click();

                if (j == vegetables.length) {
                    break;
                }
            }

        }
    }
}
