package tests;

import base.BaseTest;
import base.DriverFactory;
import org.testng.annotations.Test;

public class TitleTest extends BaseTest {
    @Test
    public void getTitle() {

        String Title = DriverFactory.get().getTitle();
        System.out.println(Title);
    }
}
