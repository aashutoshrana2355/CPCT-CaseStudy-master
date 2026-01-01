package com.cpctcasestudy;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

import com.utility.Helper;
import library.Resuablility;

public class CPCTCaseStudyTest {

	WebDriver driver;
	@BeforeTest
	public void cpct() {
		
		
//		A:- Go To The Url:https://www.google.com/maps 
		driver = Helper.startBrowser("Edge");
		driver.get("https://www.google.com/maps");
		
//		B:- Search For "Wankhede Stadium" And Then Click On Maps
		driver.findElement(By.xpath("//input[@id='searchboxinput']")).sendKeys("Wankhede Stadium",Keys.ENTER);
		
//		C:- Save The Screenshot At This Test Execution Instant
		Resuablility.ssCaptured(driver, "Before Execution");
		
		
//		D:- Verify The Text Present "Stadium" In The Left Frame
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement mytext = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//h1[normalize-space()='Wankhede Stadium']")));
        String text = mytext.getText();
        System.out.println();
        System.out.println("String is:- "+ text);
        if (text.contains("stadium") || text.contains("Stadium")) {
              System.out.println("Verification Passed: Text contains 'stadium'");
               } else {
                 System.out.println("Verification Failed: Text does not contain 'stadium'");
             }
           System.out.println();
           
           
//      E:- Verify The Title "Wankhede Stadium - Google Maps" 
		String title = driver.getTitle();
		System.out.println("Title is:- "+ title);
		if(title.equals("Wankhede Stadium - Google Maps")) {
			System.out.println("Verification Passed: Title Is Verified");
        } else {
          System.out.println("Verification Failed: Title Does Not Verified");
         }
			
		System.out.println();
		 
		 
		
//		F:- Print The Rating Points And Number Of Reviews In The Console
 		 
		String rating = 	driver.findElement(By.xpath(" //span[contains(text(),'4.5')]")).getText();
		System.out.println("Ratings Points Are :-" + rating);
		
		System.out.println();
		  
	        String Reviews = driver.findElement(By.xpath("//span[@aria-label='39,941 reviews']")).getText();
	        System.out.println("Number Of Reviews Are :-" + Reviews);
	        System.out.println();
	        
//	     G:- Verify The Link " mumbaicricket.com" Is Present   
	        
	        String link = driver.findElement(By.xpath("//div[contains(text(),'mumbaicricket.com')]")).getText();
	         
	        if(link.equals("mumbaicricket.com")) {
				System.out.println("Verification Passed: Link mumbaicricket.com Is Verified");
	        } else {
	          System.out.println("Verification Failed: Link mumbaicricket.com Does Not Verified");
	         }
	        System.out.println();
	        
	        
//	       H:-  Print The Address Above The Link  mumbaicricket.com 
	       String address = driver.findElement(By.xpath("//div[contains(@class,'Io6YTe fontBodyMedium kR99db fdkmkc')][normalize-space()='Netaji Subhash Chandra Bose Rd, Churchgate, Mumbai, Maharashtra 400020']")).getText();
	       System.out.println("The Address Is :-" + address);
	       System.out.println();
	       
	       
//	       I:- Verify That The Phone Number "022 2279 5500" Is Present

	       String number=  driver.findElement(By.xpath("//span[@class='DkEaL']")).getText();
	       if(number.equals("022 2279 5500")) {
				System.out.println("Verification Passed: Phone Number 022 2279 5500 Is Present");
	        } else {
	          System.out.println("Verification Failed: Phone Number 022 2279 5500 Is Not Present");
	         }
	        
	       System.out.println();
	       
	       
//	       J:- Save The Screenshot Image At This Test Execution Instant
			Resuablility.ssCaptured(driver, "After Execution");

	      
		 
        driver.quit();
	}
	
	
	
}
