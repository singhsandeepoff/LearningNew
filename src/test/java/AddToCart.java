import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.util.Arrays;
import java.util.List;

public class AddToCart {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        int j = 0;

        //expected array
        String[] vegetables = {"Brocolli", "Cucumber", "Beetroot", "Tomato", "Mushroom"};
        driver.get("https://rahulshettyacademy.com/seleniumPractise/");
        Thread.sleep(3000);

        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));

        for (int i = 0; i < products.size(); i++) {

            //Cucumber - 1 Kg

            String[] name = products.get(i).getText().split("-");
            //name[0] = Cucumber
            String formattedName = name[0].trim();

            //fornmat it to get actual vegetable name
            //convert array into array list
            //check whether the name is present in the array list or not


            List vegetableList = Arrays.asList(vegetables);

            if (vegetableList.contains(formattedName)) {
                j++;
                //click on add to cart
                //driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click(); - text changes when we click on it

                driver.findElements(By.cssSelector("div[class='product-action']")).get(i).click();

                if (j == vegetables.length) {
                    break;
                }

            }

        }

    }
}
