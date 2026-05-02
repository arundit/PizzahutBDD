package testBase;

import java.io.File;
import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.io.FileHandler;




public class BaseClass {
	protected static WebDriver driver;
	protected static Logger log;
	private FileInputStream fis;
	private Properties pro;
	private String bro;
	
	
	
	protected String expLoc;
	
	
	
	public void setUp() throws Exception {
		log = LogManager.getLogger(BaseClass.class);
		Map<String, Object> prefs = new HashMap<String, Object>();
		try {
			prefs.put("profile.default_content_setting_values.notifications", 2);
			prefs.put("profile.default_content_setting_values.geolocation", 2);
		}catch (Exception e){
			log.warn("pop up not displayed");
		}
	
		fis=new FileInputStream("./src/test/resources/config.properties");
		pro=new Properties();
		pro.load(fis);
		bro=pro.getProperty("browser");
		
		
		switch(bro.toLowerCase())
		{
		case "chrome":
			ChromeOptions options=new ChromeOptions();
			options.setExperimentalOption("prefs", prefs);
			driver=new ChromeDriver(options);
			break;
		case "edge":
			 EdgeOptions optionsEdge = new EdgeOptions();
			 optionsEdge.setExperimentalOption("prefs", prefs);
			 driver= new EdgeDriver(optionsEdge);
			
			break;
		default:
	        log.error("Invalid browser specified in config.properties: " + bro);
	        throw new RuntimeException("Browser not supported: " + bro);
		}
		
	
		
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	}
	
	public void tearDown() throws  Exception {
		driver.quit();
		
	}
	public byte[] captureScreenAsBytes() {
	    byte[] screenshotBytes = null;

	    try {
	        TakesScreenshot ts =(TakesScreenshot)driver;
	        screenshotBytes = ts.getScreenshotAs(OutputType.BYTES);
	    }catch(Exception e) {
	        e.printStackTrace();
	    }

	    return screenshotBytes;
	}


}
