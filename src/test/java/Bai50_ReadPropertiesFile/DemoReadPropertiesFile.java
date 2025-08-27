package Bai50_ReadPropertiesFile;

import com.viettester.helper.PropertiesHelper;
import org.testng.annotations.Test;

public class DemoReadPropertiesFile {
    @Test
    public void testReadFile() {
        //Load all properties file
        PropertiesHelper.loadAllFiles();
        //get value
        System.out.println("BROWSER: " + PropertiesHelper.getValue("browser"));
        System.out.println("URL: " + PropertiesHelper.getValue("url"));
        System.out.println("EMAIL: " + PropertiesHelper.getValue("email"));
        System.out.println("PASSWORD: " + PropertiesHelper.getValue("password"));
        System.out.println("MESSAGE1: " + PropertiesHelper.getValue("message1"));
    }

    @Test
    public void setDataProperties() {
        PropertiesHelper.setFile("src/main/resources/configs/configs.properties");
        //Goij hamf setValue
        PropertiesHelper.setValue("headless", "yes");
    }
}
