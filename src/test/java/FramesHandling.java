import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.util.List;

public class FramesHandling {

    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/droppable/");

        //select the frame
        System.out.println(driver.findElements(By.tagName("iframe")).size());

        driver.switchTo().frame(0); // switch to frame using index
        driver.switchTo().frame(driver.findElement(By.cssSelector("iframe.demo-frame"))); // switch using web element

        //select the draggable element
        driver.findElement(By.id("draggable")).click();

        //actions class to perform drag and drop
        Actions a = new Actions(driver);
        a.dragAndDrop(driver.findElement(By.id("draggable")), driver.findElement(By.id("droppable"))).build().perform();

        driver.switchTo().defaultContent(); // to come back from the frame window
    }
}
