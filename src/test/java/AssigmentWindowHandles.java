import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class AssigmentWindowHandles {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://the-internet.herokuapp.com");
        driver.findElement(By.cssSelector("a[href='/windows']")).click();
        driver.findElement(By.cssSelector("a[href='/windows/new']")).click();

        Set<String> Windows = driver.getWindowHandles();
        Iterator<String> it = Windows.iterator();
        String parentId = it.next();
//        String childId = it.next(); // no need to declare another variable
        driver.switchTo().window(it.next());

        System.out.println(driver.findElement(By.cssSelector(".example")).getText());
        driver.switchTo().window(parentId);
        System.out.println(driver.findElement(By.cssSelector(".example")).getText().split("Click")[0]);
    }
}
