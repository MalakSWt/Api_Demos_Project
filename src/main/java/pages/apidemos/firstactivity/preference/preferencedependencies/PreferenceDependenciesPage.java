package pages.apidemos.firstactivity.preference.preferencedependencies;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import pages.apidemos.BasePage;

public class PreferenceDependenciesPage extends BasePage {
    public PreferenceDependenciesPage(AndroidDriver driver) {
        super(driver);
    }
    private final By wificheckbox = AppiumBy.id("android:id/checkbox");
    private final By wifiSettingbtnbtn = AppiumBy.xpath("//android.widget.TextView[@resource-id=\"android:id/title\" and @text=\"WiFi settings\"]");
    private final By wifiNameField = AppiumBy.id("android:id/edit");
    private final By okbtn = AppiumBy.id("android:id/button1");


    public void clickOnWifiCheckbox(){
        actions.click(wificheckbox);
    }
    public void clickOnWifiSettingBtn(){
        actions.click(wifiSettingbtnbtn);
    }
    public void enterWifiName(String wifiname){
        actions.sendTextToElement(wifiNameField,wifiname);

    }
    public void clickOnOkBtn(){
        actions.click(okbtn);
    }
}
