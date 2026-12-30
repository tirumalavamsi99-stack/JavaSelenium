package com.example;

//import static org.junit.Assert.assertTrue;
//import org.junit.Test;
import org.testng.annotations.*;
import static org.testng.asserts.Assertion.*;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    /**
     * Rigorous Test :-)
     */
    @Test
    public void shouldAnswerWithTrue()
    {
        //assertTrue( true );
        System.setProperty("webdriver.chrome.driver", "driver/chromedriver");
        ChromeOptions opt =new ChromeOptions();
        opt.addArguments("--incognito");
        WebDriver driver =new ChromeDriver(opt);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://parabank.parasoft.com/");
        System.out.println("Page title is "+ driver.getTitle());
        driver.findElement(By.xpath("//input[contains(@name,'username')]")).sendKeys("john");
        driver.findElement(By.xpath("//input[contains(@name,'password')]")).sendKeys("demo");
        driver.findElement(By.xpath("//input[contains(@value,'Log In')]")).click();
        String text =driver.findElement(By.xpath("//h1[contains(text(),'Accounts Overview')]")).getText();
        System.out.println(text);
        driver.findElement(By.xpath("//a[contains(text(),'Log Out')]")).click();
        //driver.findElement(By.xpath("//a[contains(text(),'Register')]")).click();
        driver.quit();
    }
}
