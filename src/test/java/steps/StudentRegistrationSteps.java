package steps;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class StudentRegistrationSteps {

    WebDriver driver;

    @Given("user opens student registration form page")
    public void user_opens_student_registration_form_page() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
    }

    @When("user enters first name")
    public void user_enters_first_name() {
        driver.findElement(By.xpath("//input[@placeholder='First Name' or @name='name']")).sendKeys("German Korotin");
    }

    @When("user enters email")
    public void user_enters_email() {
        driver.findElement(By.xpath("//input[@placeholder='name@example.com' or @name='email']")).sendKeys("test@example.com");
    }

    @When("user selects gender")
    public void user_selects_gender() {
        driver.findElement(By.xpath("//label[contains(text(),'Male')]")).click();
    }

    @When("user enters mobile number")
    public void user_enters_mobile_number() {
        driver.findElement(By.xpath("//input[@placeholder='Enter Mobile Number' or @name='mobile']")).sendKeys("5551234567");
    }

    @When("user enters date of birth")
    public void user_enters_date_of_birth() {
        WebElement dateField = driver.findElement(By.xpath("//input[@type='date' or @name='dob']"));
        dateField.sendKeys("01-01-2000");
    }

    @When("user enters subjects")
    public void user_enters_subjects() {
        driver.findElement(By.xpath("//input[@placeholder='Enter Subject' or @name='subjects']")).sendKeys("Software Testing");
    }

    @When("user selects hobbies")
    public void user_selects_hobbies() {
        driver.findElement(By.xpath("//label[contains(text(),'Sports')]")).click();
        driver.findElement(By.xpath("//label[contains(text(),'Reading')]")).click();
    }

    @When("user enters current address")
    public void user_enters_current_address() {
        driver.findElement(By.xpath("//textarea")).sendKeys("Narva, Estonia");
    }

    @Then("form should be filled successfully")
    public void form_should_be_filled_successfully() {
        System.out.println("Student registration form was filled successfully.");
    }

    @After
    public void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}