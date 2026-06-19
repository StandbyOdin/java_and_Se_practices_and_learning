package org.example;
import org.openqa.selenium.chrome.ChromeDriver;import org.openqa.selenium.support.ui.FluentWait;import org.openqa.selenium.support.ui.Wait;
import java.time.Duration;import java.util.NoSuchElementException;import java.util.function.Function;
import org.openqa.selenium.By;import org.openqa.selenium.WebDriver;import org.openqa.selenium.WebElement;

public class fluentWaitWebElementHandle {



        public static void main(String[] args) {
            WebDriver driver=new ChromeDriver();// TODO Auto-generated method stub
            driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
            driver.findElement(By.cssSelector("[id='start'] button")).click();
            Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30))                .pollingEvery(Duration.ofSeconds(3))                .ignoring(NoSuchElementException.class);
            WebElement foo = wait.<WebElement>until(new Function<WebDriver, WebElement>() {
                public WebElement apply(WebDriver driver) {
                    if (driver.findElement(By.cssSelector("[id='finish'] h4")).isDisplayed()) {
                        return driver.findElement(By.cssSelector("[id='finish'] h4"));
                    } else
                        return null;
                }
            });
            System.out.println(driver.findElement(By.cssSelector("[id='finish'] h4")).getText());
        }}


