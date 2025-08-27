package Bai49_ParallelExecutionPOM.pages;

import com.viettester.drivers.DriverManager;
import com.viettester.keywords.WebUI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class LoginPage {
    private String url = "https://crm.anhtester.com/admin/authentication";


    //Khai bo tất cả objec (element) trên page này
    // Thuộc kiểu đối tượng By (Thuộc của Selenium)
    By headerLoginPage = By.xpath("(//h1[normalize-space()='Login'])[1]");
    By inputEmail = By.xpath("//input[@id='email']");
    By inputPassword = By.xpath("//input[@id='password']");
    By buttonLogin = By.xpath("//button[normalize-space()='Login']");
    By dashboardOption = By.xpath("//i[@class='fa fa-align-left']");
    By errorMessage = By.xpath("//div[@class='text-center alert alert-danger']");

    //Xây dựng các hàm xử lý trên chính page này
    private void setInputEmail(String email) {

        WebUI.setText(inputEmail, email);
    }

    private void setInputPassword(String password) {
        WebUI.setText(inputPassword, password);
        System.out.println("Set Password value:" + password);
    }

    private void clickButtonLogin() {
        WebUI.clickElement(buttonLogin);
        System.out.println("Set click button value:" + buttonLogin);
    }

    public DashboardPage loginCRM(String email, String password) {

        WebUI.openURL(url);
        System.out.println("Navigate to URL:" + url);
        setInputEmail(email);
        setInputPassword(password);
        clickButtonLogin();
        //wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardIcon));

        return new DashboardPage();

    }

    public void verifyLoginSuccess() {
        try {
            WebElement successElement = DriverManager.getDriver().findElement(dashboardOption); // id có thể thay đổi tuỳ web
            if (successElement.isDisplayed()) {
                System.out.println("Login successfully");
            } else {
                System.out.println("Login failed");
            }
        } catch (Exception e) {
            System.out.println("Login failed");
        }
    }

    public void verifyLoginFail() {
        Assert.assertTrue(DriverManager.getDriver().findElement(errorMessage).isDisplayed(), "Error Message not displayed");
        Assert.assertEquals(WebUI.getElementText(errorMessage), "Invalid email or password");
    }

    public void verifyRedirectLoginPage() {
        System.out.println("Verify redirect to Login page");
        Assert.assertTrue(DriverManager.getDriver().findElement(headerLoginPage).isDisplayed(), "Header of Login page not displayed");
        Assert.assertEquals(WebUI.getElementText(headerLoginPage), "Login", "Invalid email or password");

    }

}
