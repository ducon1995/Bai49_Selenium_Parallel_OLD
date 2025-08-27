package common;

import com.viettester.drivers.DriverFactory;
import com.viettester.drivers.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {

    @BeforeMethod(alwaysRun = true)
    @Parameters({"browser"})
    public void setUp(@Optional("chrome") String browserName) {
        // Cho phép override bằng -Dbrowser=...
        String browser = System.getProperty("browser", browserName);

        WebDriver d = DriverFactory.create(browser);
        DriverManager.setDriver(d);
        System.out.println("Launching " + browserName + " browser...");

        d.manage().window().maximize();
        d.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        try {
            DriverManager.quit();
        } finally {
            DriverManager.unload();
        }
    }

    // Viết các hàm khởi chạy cho từng Browser đó
//    private WebDriver initChromeDriver() {
//        WebDriver driver;
//        System.out.println("Launching Chrome browser...");
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        return driver;
//    }
//
//    private WebDriver initEdgeDriver() {
//        System.setProperty("webdriver.edge.driver", "D:\\edgedriver\\msedgedriver.exe");
//        WebDriver driver;
//        System.out.println("Launching Edge browser...");
//        driver = new EdgeDriver();
//        driver.manage().window().maximize();
//        return driver;
//    }
//
//    private WebDriver initFirefoxDriver() {
//        WebDriver driver;
//        System.out.println("Launching Firefox browser...");
//        driver = new FirefoxDriver();
//        driver.manage().window().maximize();
//        return driver;
//    }
//
//    @AfterMethod
//    public void closeDriver() {
//        if (DriverManager.getDriver() != null) {
//            DriverManager.quit();
//        }
//    }
}



