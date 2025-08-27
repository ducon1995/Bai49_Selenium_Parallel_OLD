package Bai49_ParallelExecutionPOM.pages;

import com.viettester.keywords.WebUI;
import org.openqa.selenium.By;

public class DashboardPage {


    private By menuDashboard = By.xpath("//span[normalize-space()='Dashboard']");
    private By menuCustomer = By.xpath("(//span[normalize-space()='Customers'])[1]");
    private By menuProjects = By.xpath("//a[@href='https://crm.anhtester.com/admin/projects']");
    private By dropDownProfile = By.xpath("//a[@class='dropdown-toggle profile tw-block rtl:!tw-px-0.5 !tw-py-1']");
    private By optionLogout = By.xpath("(//a[@href='#'][normalize-space()='Logout'])[2]");
    private By optionProfile = By.xpath("(//a[normalize-space()='My Profile'])[2]");

    public CustomerPage clickMenuCustomer() {

        WebUI.clickElement(menuCustomer);
        System.out.println("click on menu customers");
        return new CustomerPage();
    }

    public void clickMenuProjectrs() {

        WebUI.clickElement(menuProjects);
        System.out.println("click on menu Projects");
    }

    public LoginPage logout() {
        WebUI.clickElement(dropDownProfile);
        System.out.println("Click on dropdow Profile");
        WebUI.sleep(1);
        WebUI.clickElement(optionLogout);
        System.out.println("Click on menu Customers");
        return new LoginPage();
    }
}

