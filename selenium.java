import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class selenium {

    public static void main(String[] args) throws InterruptedException {
        
        System.setProperty("webdriver.chrome.driver", "C:\\Users\\HP\\Selenium\\chromedriver-win64\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get("http://www.amazon.in");
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Poco F7");
        Thread.sleep(3000);
        driver.findElement(By.className("nav-search-submit-text")).click();
        driver.findElement(By.linkText("POCO")).click();
        Thread.sleep(3000);
        js.executeScript("window.scrollBy(0,300)");
        Thread.sleep(5000);
        driver.navigate().to("http://www.facebook.com");
        Thread.sleep(3000);
        driver.navigate().back();
        Thread.sleep(3000);
        driver.quit();


        
    }
}

//nav-search-bar-form