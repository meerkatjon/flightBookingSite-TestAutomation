import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

//@BeforeTest
public class FlightSite {

    public static WebDriver driver;

@BeforeTest
    public static void setUp(){
    //System.setProperty();
     driver = new ChromeDriver();
    driver.get("https://www.spicejet.com/");
    driver.manage().window().fullscreen();
}

//testing drop down - choosing number of passengers
@Test
    public static void dropDownTest() throws InterruptedException {
    driver.findElement(By.xpath("//div[@data-testid='home-page-travellers']")).click();
    Thread.sleep(2000L);
    int i=1;
    while(i<5){
        driver.findElement(By.xpath("//div[@data-testid='Adult-testID-plus-one-cta']")).click();
        i++;
    }
   driver.findElement(By.cssSelector("div[dir*='auto']")).click();
    System.out.println(driver.findElement(By.xpath("//div[@data-testid='home-page-travellers']")).getText());

}



}
