package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDownOption {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.findElement(By.id("divpaxinfo")).click();
        Thread.sleep(2000);
        //We need to click more than 3 or 4 times in one object we can repeat the same line of code, but also created a loop.
        //driver.findElement(By.id("hrefIncAdt")).click();
        //driver.findElement(By.id("hrefIncAdt")).click();
        //driver.findElement(By.id("hrefIncAdt")).click();
        //while loop
//        int i = 1; //the star of my loop
//        while(i<5) //compare
//        {
//            driver.findElement(By.id("hrefIncAdt")).click();
//            ++i; //condition to increment each time
//        }
        //for loop
        for(int i=1;i<5;i++)
        {
            driver.findElement(By.id("hrefIncAdt")).click();
        }
        driver.findElement(By.id("btnclosepaxoption")).click();
        System.out.println(driver.findElement(By.id("divpaxinfo")).getText());



    }
}
