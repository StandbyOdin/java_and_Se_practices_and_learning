package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;

public class ExerciseE2E {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        String[] password = getPassword(driver);
        String[] username = getUsername(driver);
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.xpath("//label[2]//span[2]")).click();
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("okayBtn")))).click();
        WebElement StaticDropdown = driver.findElement(By.xpath("//select[@class='form-control']"));
        Select dropdown = new Select(StaticDropdown);
        dropdown.selectByIndex(2);
        driver.findElement(By.id("terms")).click();
        driver.findElement(By.id("signInBtn")).click();


    }
    public static String[] getUsername(WebDriver driver){
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        String resourcePasswordAndUsername = driver.findElement(By.xpath("//p[@class='text-center text-white']")).getText();
        String[] getUsername = resourcePasswordAndUsername.split("and");
        String[] username = getUsername[0].split("is");
        return username[1].split(" ");
    }
    public static String[] getPassword(WebDriver driver) {
        driver.get("https://rahulshettyacademy.com/loginpagePractise/");
        String resourcePasswordAndUsername = driver.findElement(By.xpath("//p[@class='text-center text-white']")).getText();
        String[] getPassword = resourcePasswordAndUsername.split("and");
        String[] password = getPassword[1].split("is");
        //return password[1].split(" ");
        String[] pass = password;

    }

}