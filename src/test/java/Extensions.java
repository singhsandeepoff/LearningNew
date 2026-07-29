import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Extensions {

    public static void main(String[] args)
    {

        ChromeOptions options = new ChromeOptions();
        // Proxy proxy = new Proxy();
        // proxy.setHttpProxy("ipaddress:4444"); // example of the proxy
        // options.setCapability("Proxy", proxy);

        options.setAcceptInsecureCerts(true);
        // String extensionPath = "/Users/imsan_d/Downloads/SelectorsHub_Production_Chromium";
        options.addArguments("--load-extension=/Users/imsan_d/Downloads/SelectorsHub_Production_Chromium");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--no-sandbox");

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("https://expired.badssl.com");

        System.out.println(driver.getTitle());
        driver.get("chrome://extensions/");
        System.out.println("Page Title: " + driver.getTitle());


    }
}

