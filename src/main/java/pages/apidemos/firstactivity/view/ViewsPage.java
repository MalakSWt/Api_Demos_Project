package pages.apidemos.firstactivity.view;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import pages.apidemos.BasePage;

public class ViewsPage extends BasePage {
    public ViewsPage(AndroidDriver driver) {
        super(driver);
    }
    private final By dragAndDropBtn = AppiumBy.accessibilityId("Drag and Drop");

    public void clickOnDragAndDropPacge(){
        actions.click(dragAndDropBtn);
    }
}
