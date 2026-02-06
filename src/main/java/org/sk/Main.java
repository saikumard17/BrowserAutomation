package org.sk;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Sleeper;
import org.sk.insta.InstaService;
import org.sk.profile.NaukariService;
import org.sk.whtsap.WhatsAppService;

import java.time.Duration;
import java.util.Timer;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        while (true) {

            System.out.println("Resume update get started");
            ChromeOptions options = new ChromeOptions();
            // The standard way for modern Chrome versions
            options.addArguments("--headless"); // Use the new headless engine

        // These three lines are the most critical for fixing the 'Crashed' error:
            options.addArguments("--no-sandbox"); // Bypass OS security model
            options.addArguments("--disable-dev-shm-usage"); // Overcome limited resource problems
            options.addArguments("--remote-allow-origins=*"); // Fixes CORS/Socket issues in newer Chrome

        // Optional but recommended for stability
            options.addArguments("--disable-gpu");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--start-maximized");
            options.addArguments("--https-first-mode");
            options.addArguments("user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
            // Specify the user data directory to store profile information (including cookies)
            options.addArguments("user-data-dir=C:\\SeleniumProfiles\\MyRememberMeProfile");

            // Initialize ChromeDriver with the configured options
            WebDriver driver = new ChromeDriver(options);

            NaukariService naukariService = new NaukariService();
            naukariService.login(driver);
            Thread.sleep(4 * 1000);
            naukariService.refresh(driver);
            Thread.sleep(2 * 1000);
            driver.close();
            System.out.println("Resume got updated");
            Thread.sleep(10*60*1000);
        }


    }
}
