package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class AutosuggestiveDropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        driver.findElement(By.id("autosuggest")).sendKeys("Me");
        Thread.sleep(3000);
        List<WebElement> DropdownOptions = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
        for(WebElement DropdownOption : DropdownOptions)
        {
            if (DropdownOption.getText().equals("Mexico"))
            {
                DropdownOption.click();
                break;
            }
        }
    }
}
