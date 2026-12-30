package com.example;

import java.sql.Time;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //System.out.println( "Hello World!" );
        System.setProperty("webdriver.chrome.driver", "driver/chromedriver");
        ChromeOptions opt =new ChromeOptions();
        opt.addArguments("--incognito");
        WebDriver driver =new ChromeDriver(opt);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://parabank.parasoft.com/");
        System.out.println("Page title is "+ driver.getTitle());
        //driver.findElement(By.xpath("//a[contains(text(),'Register')]")).click();
        driver.quit();
    }
}