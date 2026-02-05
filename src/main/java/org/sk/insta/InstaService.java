package org.sk.insta;

import org.openqa.selenium.WebDriver;

public class InstaService {

    public Boolean login(WebDriver driver){
        driver.get("https://www.instagram.com/");
        return Boolean.TRUE;
    }
}
