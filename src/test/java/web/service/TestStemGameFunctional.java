package web.service;

import static org.junit.Assert.assertTrue;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestStemGameFunctional {

    private WebDriver driver;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver",
                "E:\\Deakin\\T3\\Sit707\\chromedriver-win\\chromedriver.exe");

        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void testFullStemGameFlow() throws InterruptedException {

        // Open login page
        driver.get("http://127.0.0.1:8080/login");

        // Login
        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys("ahsan");

        driver.findElement(By.id("passwd")).clear();
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");

        driver.findElement(By.id("dob")).clear();
        driver.findElement(By.id("dob")).sendKeys("2000-01-01");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        Thread.sleep(2000);
        assertTrue(driver.getCurrentUrl().contains("/q1"));

        // Q1: 5 + 5 = 10
        driver.findElement(By.id("number1")).clear();
        driver.findElement(By.id("number1")).sendKeys("5");

        driver.findElement(By.id("number2")).clear();
        driver.findElement(By.id("number2")).sendKeys("5");

        driver.findElement(By.id("result")).clear();
        driver.findElement(By.id("result")).sendKeys("10");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        Thread.sleep(2000);
        assertTrue(driver.getCurrentUrl().contains("/q2"));

        // Q2: 10 - 5 = 5
        driver.findElement(By.id("number1")).clear();
        driver.findElement(By.id("number1")).sendKeys("10");

        driver.findElement(By.id("number2")).clear();
        driver.findElement(By.id("number2")).sendKeys("5");

        driver.findElement(By.id("result")).clear();
        driver.findElement(By.id("result")).sendKeys("5");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        Thread.sleep(2000);
        assertTrue(driver.getCurrentUrl().contains("/q3"));

        // Q3: 5 * 5 = 25
        driver.findElement(By.id("number1")).clear();
        driver.findElement(By.id("number1")).sendKeys("5");

        driver.findElement(By.id("number2")).clear();
        driver.findElement(By.id("number2")).sendKeys("5");

        driver.findElement(By.id("result")).clear();
        driver.findElement(By.id("result")).sendKeys("25");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        Thread.sleep(2000);
        assertTrue(driver.getPageSource().contains("Correct"));
    }

    @Test
    public void testInvalidLoginShowsError() throws InterruptedException {

        driver.get("http://127.0.0.1:8080/login");

        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys("wrong");

        driver.findElement(By.id("passwd")).clear();
        driver.findElement(By.id("passwd")).sendKeys("wrong");

        driver.findElement(By.id("dob")).clear();
        driver.findElement(By.id("dob")).sendKeys("2000-01-01");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        Thread.sleep(2000);

        assertTrue(driver.getCurrentUrl().contains("/login"));
        assertTrue(driver.getPageSource().contains("Incorrect credentials"));
    }

    @Test
    public void testWrongQ1AnswerShowsError() throws InterruptedException {

        driver.get("http://127.0.0.1:8080/login");

        driver.findElement(By.id("username")).clear();
        driver.findElement(By.id("username")).sendKeys("ahsan");

        driver.findElement(By.id("passwd")).clear();
        driver.findElement(By.id("passwd")).sendKeys("ahsan_pass");

        driver.findElement(By.id("dob")).clear();
        driver.findElement(By.id("dob")).sendKeys("2000-01-01");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        Thread.sleep(2000);
        assertTrue(driver.getCurrentUrl().contains("/q1"));

        // Wrong Q1 answer
        driver.findElement(By.id("number1")).clear();
        driver.findElement(By.id("number1")).sendKeys("5");

        driver.findElement(By.id("number2")).clear();
        driver.findElement(By.id("number2")).sendKeys("5");

        driver.findElement(By.id("result")).clear();
        driver.findElement(By.id("result")).sendKeys("99");

        driver.findElement(By.xpath("//input[@type='submit']")).click();

        Thread.sleep(2000);

        assertTrue(driver.getCurrentUrl().contains("/q1"));
        assertTrue(driver.getPageSource().contains("Wrong answer"));
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}