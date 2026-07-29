import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.net.*;
import java.util.List;

public class BrokenLinks {
    public static void main(String[] args) throws IOException, URISyntaxException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        //broken URL
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        // Step -1 - to get all the URLs tied up to the links using Selenium
        // java methods will call the URL's and gets you the status code
        // if status code is >400, then that URL is not working -> link which tied to URL is broken

        List<WebElement> links = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
        SoftAssert softAssert = new SoftAssert();

        for (WebElement link : links) {
            String url = link.getAttribute("href");               //String url = driver.findElement(By.cssSelector("a[href*='brokenlink']")).getAttribute("href");

            HttpURLConnection conn = (HttpURLConnection) new URI(url).toURL().openConnection();
            conn.setRequestMethod("HEAD");
            conn.connect();
            int respCode = conn.getResponseCode();
            System.out.println("Response Code : " + respCode);

            //soft assertion will keep the code running and will not terminate if the assertion fails
            softAssert.assertTrue(respCode<400, url + " is broken with " +respCode);
//            if(respCode>400)
//            {
//                System.out.println(url + " is broken with " +respCode);
//                Assert.assertTrue(false); // hard assertion
//            }

        }
        softAssert.assertAll();

    }

}
