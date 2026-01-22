package tests;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import pages.apidemos.firstactivity.preference.PreferencePage;
import pages.apidemos.firstactivity.preference.preferencedependencies.PreferenceDependenciesPage;
import pages.apidemos.firstactivity.view.ApiDemosPage;
import pages.apidemos.firstactivity.view.ViewsPage;
import pages.apidemos.firstactivity.view.draganddrop.DragAndDropPage;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

public class BaseTest {
    private final AppiumDriverLocalService appiumServer;
    protected AndroidDriver driver;
    WebDriverWait wait;
    protected ApiDemosPage apiDemosPage ;
    protected PreferencePage preferencePage ;
    protected PreferenceDependenciesPage preferenceDependenciesPage ;
    protected ViewsPage viewsPage ;
    protected DragAndDropPage dragAndDropPage ;


    public BaseTest(){
        this.appiumServer = new AppiumServiceBuilder()
                .withAppiumJS(new File("C:\\Users\\GT\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
                .withIPAddress("127.0.0.1").usingPort(4723).build();
    }

    @BeforeClass
    public void initiateAppiumServer(){
        appiumServer.start();
    }
    @BeforeMethod
    public void StartDriver() throws MalformedURLException, URISyntaxException {
        CreateDriver();
        createObjects();
    }
    @AfterMethod
    public void closeDriver(){
        driver.quit();
    }
    @AfterClass
    public void closeServer(){
        appiumServer.stop();
    }
    public void CreateDriver() throws URISyntaxException, MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setDeviceName("Pixel 4");
        options.setApp("C:\\Users\\GT\\IdeaProjects\\Appium2\\src\\test\\resources\\ApiDemos-debug.apk");
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723/").toURL(),options);

    }
    public void createObjects(){
         this.apiDemosPage = new ApiDemosPage(driver) ;
         this.preferencePage = new PreferencePage(driver);
         this.preferenceDependenciesPage = new PreferenceDependenciesPage(driver);
         this.viewsPage = new ViewsPage(driver);
         this.dragAndDropPage = new DragAndDropPage(driver);

    }

}
