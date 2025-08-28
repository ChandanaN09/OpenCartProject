package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.hpsf.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	public Logger logger;
	public static WebDriver driver;
	public Properties p;
	
	@BeforeClass(groups={"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	 public void setup(String os,String br) throws IOException {
			
		logger =LogManager.getLogger(this.getClass());
		FileReader file= new FileReader(".//src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
	
		
		switch(br.toLowerCase()) {
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default:
			System.out.println("Invalid browser name....."); return;
		}
			
		driver=new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL"));//reading url from popertiesfile
		driver.manage().window().maximize();		
	}
	@AfterClass(groups={"Sanity","Regression","Master"})
	public void tearDown() {
		driver.quit();
	}
	public String randomeString() {
		String generatedstring = RandomStringUtils.randomAlphabetic(4);
		return generatedstring;
		}
	public String randomeNumber() {
		String generatednum = RandomStringUtils.randomNumeric(10);
		return generatednum;
		}
	public String randomeAlphaNumeric() {
		String generatedstring = RandomStringUtils.randomAlphabetic(4);
		String generatednum = RandomStringUtils.randomNumeric(10);
		return (generatedstring+"_"+generatednum);
		}
	
	public String captureScreen(String tname) {
		String timeStamp =new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
			TakesScreenshot takesScreenshot=(TakesScreenshot) driver;
				File sourceFile =takesScreenshot.getScreenshotAs (OutputType.FILE);
				String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp +".png";
				File targetFile=new File(targetFilePath);
				sourceFile.renameTo(targetFile);
				return targetFilePath;


	}


}
