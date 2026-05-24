package ecommerceproject.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import com.fasterxml.jackson.databind.ObjectMapper;

import ecommerceproject.pageobjects.Loginpage;

import java.time.Duration;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
    public WebDriver driver;
    public Loginpage landingPage;

    public  WebDriver initializeDriver()  throws IOException{

        Properties prop = new Properties();
        FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\Recsources\\GlobalData.properties");
        prop.load(file);
        String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");
         // prop.getProperty("browser");

        if(browserName.equalsIgnoreCase("chrome")){
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        else if(browserName.equalsIgnoreCase("edge")){
            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
            
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        return driver; 
    }

    public  List<HashMap<String,String>> getJsonDataToMap(String filePath) throws IOException{
      String jsonContent = FileUtils.readFileToString(new File(filePath), 
      StandardCharsets.UTF_8);
      ObjectMapper mapper = new ObjectMapper();
      List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){

      });
      return data;
    }

    public String getScreenshot(String testCaseName,WebDriver driver) throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        String filePath = System.getProperty("user.dir")
                + "\\reports\\"
                + testCaseName
                + ".png";

        File file = new File(filePath);

        FileUtils.copyFile(source, file);

        return filePath;
    }

    @BeforeMethod (alwaysRun=true)
    public Loginpage launchApplication() throws IOException{
        driver = initializeDriver();
        landingPage = new Loginpage(driver);
        landingPage.goTo();
        return landingPage;
    }

    @AfterMethod (alwaysRun=true)
    public void tearDown(){
        driver.close();
    }
}
