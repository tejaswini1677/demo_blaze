package hooks;

import io.cucumber.java.Before;

import io.cucumber.java.After;
import utils.DriverFactory;

public class Hooks {

    @Before
    public void LaunchBrowser() {
        DriverFactory.initDriver();
    }

    @After
    public void CloseBrowser() {
        DriverFactory.quitDriver();
    }
}
