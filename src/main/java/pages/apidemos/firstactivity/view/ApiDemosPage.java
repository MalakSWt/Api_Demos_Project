package pages.apidemos.firstactivity.view;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import pages.apidemos.BasePage;

public class ApiDemosPage extends BasePage {

    public ApiDemosPage(AndroidDriver driver) {
        super(driver);
    }
    private final By prefrencebtn = AppiumBy.accessibilityId("Preference");
    private final By viewbtn = AppiumBy.accessibilityId("Views");

    public void clickOnPreferencesBtn(){
        actions.click(prefrencebtn);

    }
    public void clickOnViewBtn(){
        actions.click(viewbtn);
    }


}
