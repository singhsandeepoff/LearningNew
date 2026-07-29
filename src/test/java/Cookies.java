import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cookies {

    public static void main(String[] args){

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().deleteCookieNamed("sessionKey");

        // session cookie - click on any link
        // login page - validate login url
       // driver.manage().addCookie("sessionKey");

        driver.get("https://www.google.com");

    }
}
