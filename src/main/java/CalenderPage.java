//
//import java.time.Duration;
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedCondition;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//
//public class CalenderPage {
//
//    private WebDriver driver;
//    Actions action;
//    WebDriverWait wait;
//    private By inputDateField = By.id("txtStartDate");
//    private By prevButton = By.cssSelector("div[style*='1'] .class='prev']");//display none /عني كده ان الحاجه مش اكتيف
//    private By nextButton = By.cssSelector("div[style*='1'] .class='next']");
//    private By switchButton = By.cssSelector("div[style*='datepicker-switch']");
//    private By yearsList = By.xpath("//*[@class='datepicker-years']/*/span[contains(@class,'year') and text()>='%d']");//عشان اختار السنه
//    private String yearString = "//span[contains(@class,'year') and (text()='%d')]";//عملت كده بناءا ع الفليو اللي هديهاله
//    By monthList= By.xpath("//span[contains(@class,'month')]");
//    String dayString ="//td[@class='day'][text()='%d']";
//
//    public CalenderPage(WebDriver driver) {
//        this.driver = driver;
//        action=new Actions(driver);
//        wait =new WebDriverWait(driver,Duration.ofSeconds(8));
//        action.scrollByAmount(0,500).pause(300).perform();
//
//    }
//
//    public void selectYear(int year) {//عشان اختار السنه
//        driver.findElement(inputDateField).click();
//        driver.findElement(switchButton).click();
//        driver.findElement(switchButton).click();
//        while (true) {
//            List<WebElement> yearsElements = driver.findElements(yearsList);
//            int firstYear = Integer.parseInt(yearsElements.get(0).getText());//عشان اجيب اول واخر سنه عشان لو اداني سنين مش في الليست اللي قدامي
//            int lastYear = Integer.parseInt(yearsElements.getLast().getText());
//
//            if (year >= firstYear && year <= lastYear) {
//                driver.findElement(By.xpath(String.format(yearString, year))).click();//السترينج اللي هيتغير والابجيكت اللي هيتحط ده ميزة ال sreing.format
//                break;
//            } else if (year < firstYear) {
//                driver.findElement(prevButton).click();
//            } else {
//                driver.findElement(nextButton).click();
//            }
//        }
//        private void selectMonth(int monthIndex){
//            wait.until(ExpectedConditions.visibilityOfAllElements(monthList));
//            List<WebElement> monthElemntsList = driver.findElements(monthList);
//            monthElemntsList.get(monthIndex-1).click();
//        }
//        private void selectDay(int day){
//            driver.findElements(By.xpath(String.format(dayString,day))).click();
//        }
//        publick void pickdate (int day,int month,int year){
//            selectYear(year);
//            selectMonth(month);
//            selectDay(day);
//        }
//    }
//    }
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CalenderPage {

     WebDriver driver;
     Actions action;
     WebDriverWait wait;

    private By inputDateField = By.id("txtStartDate");
    private By prevButton = By.cssSelector("div[style=''] th[class='prev']");
    private By nextButton = By.cssSelector("div[style=''] th[class='next']");
    private By switchButton = By.cssSelector("div[style=''] th[class='datepicker-switch']"); // سيبته زي ما هو
//    private By switchButton=By.className("datepicker-switch");
//    private By secondswitchButton=By.xpath("div[class='datepicker-months'] th[class='datepicker-switch']");

    private By yearsList = By.xpath("//span[contains(@class,'year')]");

    private String yearString = "//span[contains(@class,'year') and (text()='%d')]";
    private By monthList = By.className("month");
    private String dayString = "//td[@class='day'][text()='%d']";

    public CalenderPage(WebDriver driver) {
        this.driver = driver;
        this.action = new Actions(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(8));
        action.scrollByAmount(0, 500).pause(300).perform();
    }

    public void selectYear(int year) {
        driver.findElement(inputDateField).click();
        driver.findElement(switchButton).click();
        driver.findElement(switchButton).click();

        while (true) {
            List<WebElement> yearsElements = driver.findElements(yearsList);

            int firstYear = Integer.parseInt(yearsElements.get(0).getText());
            int lastYear = Integer.parseInt(yearsElements.get(yearsElements.size() - 1).getText());

            if (year >= firstYear && year <= lastYear) {
                driver.findElement(By.xpath(String.format(yearString, year))).click();//بتاخد السترينج اللي انا عايزه او الابجوكت اللي عاوز ابدله وبترجعلي سترينج بعديها
                break;
            } else if (year < firstYear) {
                driver.findElement(prevButton).click();
            } else {
                driver.findElement(nextButton).click();
            }
        }
    }

    private void selectMonth(int monthIndex) {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(monthList));
        List<WebElement> monthElementsList = driver.findElements(monthList);
        monthElementsList.get(monthIndex - 1).click();
    }

    private void selectDay(int day) {
        WebElement dayElement = driver.findElement(By.xpath(String.format(dayString, day)));
        dayElement.click();
    }

    public void pickDate(int day, int month, int year) {
        selectYear(year);
        selectMonth(month);
        selectDay(day);
    }
}
