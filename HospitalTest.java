
package com.system;

import java.time.Duration;
import java.time.LocalDate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HospitalTesting {

    @Test
    public void hospitalTesting() {

        WebDriver driver = new ChromeDriver();

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        try {

            // 1. Open Hospital Website

            driver.manage().window().maximize();

            driver.get("file:///C:/Users/dell/eclipse-workspace/HospitalMangementTesting/src/main/java/Hospital.html");

            System.out.println("Website Opened");

            // 2. Verify Website Title

            String title = driver.getTitle();

            Assert.assertEquals(
                title, "Hospital Management System"
            );

            System.out.println("Title Verified Successfully");


            // 3. Enter Username

            driver.findElement(By.id("username"))
                  .sendKeys("admin");

            // 4. Enter Password

            driver.findElement(By.id("password"))
                  .sendKeys("1234");

            // 5. Click Login Button

            driver.findElement(By.id("loginBtn"))
                  .click();

            // Wait until Dashboard is Visible

            wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("doctor")
                )
            );

            System.out.println("Login Successful");


            // 6. Select Doctor

            Select doctor = new Select(
                driver.findElement(By.id("doctor"))
            );

            doctor.selectByVisibleText("Dr. Sharma");

            System.out.println("Doctor Selected");


            // 7. Select Department

            Select department = new Select(
                driver.findElement(By.id("department"))
            );

            department.selectByVisibleText("Cardiology");

            System.out.println("Department Selected");


            // 8. Enter Appointment Date

            String appointmentDate =
                LocalDate.now().plusDays(7).toString();

            driver.findElement(By.id("date"))
                  .sendKeys(appointmentDate);

            System.out.println("Appointment Date Entered");


            // 9. Click Book Appointment

            driver.findElement(By.id("bookBtn"))
                  .click();


            // 10. Verify Appointment Confirmation

            String result = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("result")
                )
            ).getText();

            Assert.assertTrue(
                result.contains("Appointment Booked Successfully"),
                "Appointment booking failed"
            );

            System.out.println(result);


            // 11. Click Logout

            driver.findElement(By.id("logoutBtn"))
                  .click();

            // Verify Login Page is Visible

            wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.id("loginBtn")
                )
            );

            System.out.println("Logout Successful");

        }

        finally {

            // Close Browser

            driver.quit();

        }

    }

}
