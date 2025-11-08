package framework.base;
import java.io.IOException;
import java.util.Optional;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import framework.utils.ExtentManager;

public class BaseTest {
    protected WebDriver driver;
    protected Properties prop;

    @BeforeClass
    @Parameters({"browser","headless"})
    public void setup(@Optional("chrome") String browser, @Optional("false") String headless) throws IOException {
        prop = new Properties();
        prop.load(getClass().getClassLoader().getResourceAsStream("config/config.properties"));
        boolean hd = Boolean.parseBoolean(headless);
        driver = DriverFactory.initDriver(browser, hd);
        driver.manage().window().maximize();
    }

    @AfterClass
    public void tearDown() {
        DriverFactory.quitDriver();
        ExtentManager.flushReports();
    }
}
