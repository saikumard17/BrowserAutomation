package org.sk.whtsap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WhatsAppService {

    public Boolean login(WebDriver driver){
        driver.get("https://web.whatsapp.com/");
        return Boolean.TRUE;
    }

    public Boolean ping(WebDriver driver) throws InterruptedException {
        driver.findElement(By.xpath("//span[text()='Kavitha']")).click();
        Thread.sleep(2*1000);
        driver.findElement(By.xpath("//div[@aria-label='Type to Kavitha']")).sendKeys("Hello");
        //driver.wait(2000);
        driver.findElement(By.xpath("//span[@data-icon='wds-ic-send-filled']")).click();
        return Boolean.TRUE;
    }
}
