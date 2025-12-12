package com.orangehrmlive.demo.browserfactory;

import com.orangehrmlive.demo.propertyreader.PropertyReader;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.time.Duration;



    /**
     * Created by Jay Vaghani
     */
    public class ManageBrowser {

        public static WebDriver driver;
        static String baseUrl = PropertyReader.getInstance().getProperty("baseUrl");
        static int implicitlyWait = Integer.parseInt(PropertyReader.getInstance().getProperty("implicitlyWait"));

        // Constructor
        public ManageBrowser() {
            PropertyConfigurator.configure(System.getProperty("user.dir") + "/src/test/resources/propertiesfile/log4j2.properties");
        }

        // ================= Start Browser =================
        public static WebDriver startBrowser() {
            String browser = PropertyReader.getInstance().getProperty("browser");
            if (browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (browser.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (browser.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            } else {
                System.out.println("Wrong browser name in properties file");
            }

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitlyWait));
            driver.get(baseUrl);

            return driver;
        }

        // ================= Select Browser =================
        public static void selectBrowser(String browser) {
            if (browser.equalsIgnoreCase("chrome")) {
                driver = new ChromeDriver();
            } else if (browser.equalsIgnoreCase("firefox")) {
                driver = new FirefoxDriver();
            } else if (browser.equalsIgnoreCase("edge")) {
                driver = new EdgeDriver();
            } else {
                System.out.println("Wrong browser name");
            }

            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitlyWait));
            driver.get(baseUrl);
        }

        // ================= Close Browser =================
        public static void closeBrowser() {
            if (driver != null) {
                driver.quit();
            }
        }
    }
