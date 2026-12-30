package com.example;


import java.time.Duration;

import org.openqa.selenium.*;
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