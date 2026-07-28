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
        WebElement checkbox = driver.findElement(By.id("checkBoxOption2"));
        checkbox.click();

        String checkboxLabel = checkbox.findElement(By.id("checkBoxOption2")).getText().trim();

     //   String checkboxLabel = checkbox.findElement(By.xpath("label");

        System.out.println(checkboxLabel);



//        WebElement staticDropdown = driver.findElement(By.id("dropdown-class-example"));
//        Select dropdown = new Select(staticDropdown);
//
//        for (int i=1; i<3;i++)
//        {
//            dropdown.selectByValue(s);
//
//            while(!dropdown.getFirstSelectedOption().getText().equals(s))
//            {
//
//            }
//        }





       // driver.quit();

    }
}
