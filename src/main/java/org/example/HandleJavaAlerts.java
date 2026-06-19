package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleJavaAlerts {
    public static void main(String[] args) throws InterruptedException {
        String name = "Yakir";
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.findElement(By.id("name")).sendKeys(name);
        driver.findElement(By.id("alertbtn")).click();
        String textofPopup = driver.switchTo().alert().getText();
        System.out.println(textofPopup);
        driver.switchTo().alert().accept();
        driver.findElement(By.id("name")).sendKeys(name);
        driver.findElement(By.id("confirmbtn")).click();
        String textofPopup2 = driver.switchTo().alert().getText();
        System.out.println(textofPopup2);
        driver.switchTo().alert().dismiss();
        Thread.sleep(2000);
        driver.quit();
    }
}
