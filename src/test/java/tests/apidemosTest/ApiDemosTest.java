package tests.apidemosTest;

import io.appium.java_client.android.AndroidDriver;
import org.testng.annotations.Test;
import pages.apidemos.firstactivity.preference.PreferencePage;
import pages.apidemos.firstactivity.preference.preferencedependencies.PreferenceDependenciesPage;
import pages.apidemos.firstactivity.view.ApiDemosPage;
import pages.apidemos.firstactivity.view.ViewsPage;
import pages.apidemos.firstactivity.view.draganddrop.DragAndDropPage;
import tests.BaseTest;

public class ApiDemosTest extends BaseTest {
    @Test
    public void wifiTest(){

        apiDemosPage.clickOnPreferencesBtn();
        preferencePage.clickOnPreferenceDependenciesBtn();
        preferenceDependenciesPage.clickOnWifiCheckbox();
        preferenceDependenciesPage.clickOnWifiSettingBtn();
        preferenceDependenciesPage.enterWifiName("Malak Pass");
        preferenceDependenciesPage.clickOnOkBtn();

    }
    @Test
    public void dragAndDropTest(){

        apiDemosPage.clickOnViewBtn();
        viewsPage.clickOnDragAndDropPacge();
        dragAndDropPage.DragFristDotTo(657,573);


    }
}
