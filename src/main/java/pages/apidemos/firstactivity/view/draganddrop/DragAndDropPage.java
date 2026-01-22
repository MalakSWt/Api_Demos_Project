package pages.apidemos.firstactivity.view.draganddrop;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import pages.apidemos.BasePage;

public class DragAndDropPage extends BasePage {
    public DragAndDropPage(AndroidDriver driver) {
        super(driver);
    }
    private final By fistRedDot = AppiumBy.xpath("//android.view.View[@resource-id=\"io.appium.android.apis:id/drag_dot_1\"]");

    public void DragFristDotTo(int x,int y){
    actions.dragAndDrop(fistRedDot,x, y);
    }
}
