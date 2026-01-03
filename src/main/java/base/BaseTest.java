package base;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseTest {
	
	public Properties p;
	public static WebDriver driver;
	
	@BeforeClass(groups= {"Master"})
	@Parameters({"browser"})
	public void set_up(String br) throws IOException {
		
		if(br.equalsIgnoreCase("chrome")) {
		
		driver = new ChromeDriver();
		}
		p= new Properties();
		FileReader file= new FileReader("./src\\test\\resources\\config,properties");
		p.load(file);
		driver.get(p.getProperty("url"));
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
	}
	@AfterClass(groups= {"Master"})
	public void tear_down() {
		driver.quit();
	}

}
