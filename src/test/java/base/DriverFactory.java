package base;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void init(){
        driver.set(new ChromeDriver());
    }

    public static WebDriver get(){
        return driver.get();
    }
    public static void quit(){
        driver.get().quit();
        driver.remove();
    }
}
