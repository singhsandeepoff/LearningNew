import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class AssignmentPracticeExercise {

    public static void main(String[] args)
    {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.cssSelector("#checkBoxOption2")).click();
        String checkbox = driver.findElement(By.cssSelector("[id='checkbox-example'] label:nth-child(3)")).getText();

        Select s = new Select(driver.findElement(By.id("dropdown-class-example")));
        s.selectByVisibleText(checkbox);

        driver.findElement(By.id("name")).sendKeys(checkbox);
        driver.findElement(By.id("alertbtn")).click();

        String alertText = driver.switchTo().alert().getText();

        if(alertText.contains(checkbox))
        {
            System.out.println("Success! The required label " +checkbox+" is present in the alert");
        }

    }
}
