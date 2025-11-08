package stepDefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import framework.base.DriverFactory;
import java.util.Properties;
import java.io.InputStream;

public class Hooks {
    @Before
    public void beforeScenario() throws Exception {
        Properties prop = new Properties();
        try (InputStream is = getClass().getClassLoader().getResourceAsStream("config/config.properties")) {
            prop.load(is);
        }
        String browser = prop.getProperty("browser","chrome");
        boolean headless = Boolean.parseBoolean(prop.getProperty("headless","false"));
        DriverFactory.initDriver(browser, headless);
    }

    @After
    public void afterScenario() {
        DriverFactory.quitDriver();
    }
}
