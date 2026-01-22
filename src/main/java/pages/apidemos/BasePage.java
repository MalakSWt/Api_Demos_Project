package pages.apidemos;

import io.appium.java_client.android.AndroidDriver;
import utilities.Actions;

public class BasePage {
    protected AndroidDriver driver;
    protected Actions actions ;
    public BasePage(AndroidDriver driver){
        this.driver = driver;
        actions = new Actions(driver);

    }
}
