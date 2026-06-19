package org.example;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class LocatorsandLoginMain {
    public static void main(String[] args) throws InterruptedException {
        //System.setProperty("webdriver.chrome.driver", "C:\\Users\\nesme\\OneDrive\\Documentos\\ChromeDriver\\chrome-win64\\chrome-win64\\chrome.exe");
        //System properties remove due an issue with versions on my browser & web driver tool.
        //Locators practice with a Login process from rahul shetty academy web practice pages.
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        String[] Password =  GetPassword(driver);
        System.out.println(Arrays.toString(Password));
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        String Username = "Yakir";
        String pagetitle = driver.getTitle();
        System.out.println(pagetitle);
        String currentpageurl = driver.getCurrentUrl();
        System.out.println(currentpageurl);
        driver.findElement(By.id("inputUsername")).sendKeys(Username);
        driver.findElement(By.name("inputPassword")).sendKeys(Password);
        driver.findElement(By.className("signInBtn")).click();
        driver.findElement(By.id("chkboxOne")).click();
        Thread.sleep(1000);
        String logginmessage = driver.findElement(By.tagName("p")).getText();
        System.out.println(logginmessage);
        Assert.assertEquals(logginmessage, "You are successfully logged in.");
        String LoginUserMessage = driver.findElement(By.cssSelector("div h2")).getText();
        System.out.println(LoginUserMessage);
        Assert.assertEquals(LoginUserMessage, "Hello "+ Username +"," );
        driver.findElement(By.xpath("//button[text()='Log Out']")).click();
        driver.quit();


    }
    public static String[] GetPassword(WebDriver driver) throws InterruptedException {
        driver.get("https://rahulshettyacademy.com/locatorspractice/");
        driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(1000);
        driver.findElement(By.cssSelector(".reset-pwd-btn")).click();
        String Password = driver.findElement(By.cssSelector("form p")).getText();
        String []GetPasswordArray = Password.split("'");
        return GetPasswordArray[1].split("'");

    }
}