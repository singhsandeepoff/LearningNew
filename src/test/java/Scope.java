import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class Scope {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // 1. Count of links on the page
        // a - anchor - is the tag for link
        System.out.println(driver.findElements(By.tagName("a")).size());

        //2. links count on the footer of the page
        //limiting the scope of WeDdriver to footer only by declaring a new driver
        WebElement footerdriver = driver.findElement(By.id("gf-BIG")); //limiting the WebDriver scope
        System.out.println(footerdriver.findElements(By.tagName("a")).size());

        //3. Count of links on the first column of the footer only.
        WebElement columndriver = footerdriver.findElement(By.cssSelector("table tbody tr td:nth-child(1) ul")); ////table/tbody/tr/td[1]/ul
        System.out.println(columndriver.findElements(By.tagName("a")).size());

        int linkCount = columndriver.findElements(By.tagName("a")).size();

        //4. click on each link in the column and check if the pages are opening and get the titles from all the tabs
        for (int i = 1; i < linkCount; i++) {
            String clickonlinkTab = Keys.chord(Keys.COMMAND, Keys.ENTER);
            columndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab); //opens all tabs
            Thread.sleep(5000);
        }
        Set<String> Windows = driver.getWindowHandles();
        Iterator<String> it = Windows.iterator();

        while (it.hasNext()) // check if the next tab is available
        {
            driver.switchTo().window(it.next());   //switch to next tabs
            System.out.println(driver.getTitle());  // get title of the tabs
        }


        driver.quit();
    }

}
