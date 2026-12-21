package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    public void setUp(){
        DriverFactory.init();
        DriverFactory.get().get("https://www.saucedemo.com");
    }

    @AfterMethod
    public void tearDown(){
        DriverFactory.quit();
    }

}
