package Hooks;

import LibraryFiles.DriverFactory;
import LibraryFiles.UtilityClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

import java.io.IOException;

public class AppHooks
{
    //    @Before(order = 1)
//    public void beforeHook1()
//    {
//        System.out.println("--running before Hook with order=1--");
//    }
//
//
//    @Before(order = 2)
//    public void beforeHook2()
//    {
//        System.out.println("--running before Hook with order=2--");
//    }
//
//
//    @After(order = 1)
//    public void afterHook1()
//    {
//        System.out.println("--running after Hook with order=1--");
//    }
//
//
//    @After(order = 2)
//    public void afterHook2()
//    {
//        System.out.println("--running after Hook with order=2--");
//    }




    @Before
    public void openBrowser() throws IOException {
        System.out.println("--Open browser--");
        String browser = UtilityClass.getPFdata("browserName");  //get browser name from property file
        DriverFactory.initializeBrowser("chrome"); //pass browser name to initializeBrowser() method
    }

    @After
    public void closeBrowser()
    {
        System.out.println("-close browser-");
        DriverFactory.driver.quit();
    }


//    @BeforeStep
//    public void beforeStep()
//    {
//        System.out.println("-before step-");
//    }
//
//    @AfterStep
//    public void afterStep()
//    {
//        System.out.println("-after step-");
//    }
}
