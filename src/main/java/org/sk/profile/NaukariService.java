package org.sk.profile;


import org.openqa.selenium.*;

import java.io.File;

public class NaukariService {


    public Boolean login(WebDriver driver){
        driver.get("https://www.naukri.com/mnjuser/profile");
        return Boolean.TRUE;
    }

    public Boolean refresh(WebDriver driver){
        //File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        //System.out.println(src.getPath());
        WebElement fileInput = driver.findElement(By.id("attachCV"));
        String filePath = "C:\\dev_sai\\resume\\SaiKumar_Full_stack_Java_Developer_7_YOE.pdf";
        fileInput.sendKeys(filePath);
        return Boolean.TRUE;
    }
}
