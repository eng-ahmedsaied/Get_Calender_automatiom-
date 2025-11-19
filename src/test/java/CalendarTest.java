import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;


public class CalendarTest {

     WebDriver driver;
    CalenderPage calenderPageObject;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.get("https://www.bestcase.com/date-calculator/");
        driver.manage().window().maximize();
        this.calenderPageObject = new CalenderPage(driver);
    }

    @Test
    public void testPickUpYear() {
        calenderPageObject.pickDate(21, 6, 1990);
    }
}
