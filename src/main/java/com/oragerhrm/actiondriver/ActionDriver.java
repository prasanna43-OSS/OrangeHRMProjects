package com.oragerhrm.actiondriver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionDriver {
 private WebDriver driver;
 private WebDriverWait wait;
 
 public ActionDriver(WebDriver driver) {
	 this.driver = driver;
	 this.wait = new WebDriverWait(driver,Duration.ofSeconds(30));
 }
 
 //wait for elements to be click able
 
}
