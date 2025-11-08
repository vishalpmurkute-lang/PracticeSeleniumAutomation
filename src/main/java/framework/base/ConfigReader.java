package framework.base;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    public static Properties load() throws Exception {
        Properties prop = new Properties();
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config/config.properties")) {
            prop.load(is);
        }
        return prop;
    }
}
