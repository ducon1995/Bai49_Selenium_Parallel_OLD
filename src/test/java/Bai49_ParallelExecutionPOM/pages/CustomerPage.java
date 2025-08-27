package Bai49_ParallelExecutionPOM.pages;

import com.viettester.drivers.DriverManager;
import com.viettester.keywords.WebUI;
import org.openqa.selenium.By;

public class CustomerPage {

    private By buttonAddNewCustomer = By.xpath("(//a[normalize-space()='New Customer'])[1]");
    private By headerCustomerPage = By.xpath("//h4[normalize-space()='Customers Summary']");
    private By inputSearch = By.xpath("//div[@id='DataTables_Table_0_filter']//input[@type='search']");

    //private By buttonAddNewCustomer = By.xpath("//a[normalize-space()='New Customer']");
    private By buttonImportCustomer = By.xpath("//a[normalize-space()='Import Customer']");
    //a[normalize-space()='Import Customers']/following-sibling::a[normalize-space()='Contacts']
    private By buttonContact = By.xpath("//a[normalize-space()='Import Customers']/following-sibling::a[normalize-space()='Contacts']");
    //private By headerCustomerPage = By.xpath("//*[@id=\"side-menu\"]/li[3]/a/span");
    private By inputSearchCustomer = By.xpath("//input[@class='form-control input-sm']");

    private By FirstItemCustomerOnTable = By.xpath("//td[@class='sorting_1']/a");

    //Add New Customer
    private By inputCompany = By.xpath("//input[@id='company']");
    private By inputVATNumber = By.xpath("//input[@id='vat']");
    private By inputPhone = By.xpath("//input[@id='phonenumber']");
    private By inputWebsite = By.xpath("//input[@id='website']");
    private By dropDownGroup = By.xpath("//button[@data-id='groups_in[]']");

    private By inputSearchGroups = By.xpath("//*[@id=\"contact_info\"]/div/div[2]/div[6]/div/div[1]/div/div[1]/input");

    private By inputAddress = By.xpath("//textarea[@id='address']");
    private By inputCity = By.xpath("//input[@id='city']");
    private By inputState = By.xpath("//input[@id='state']");
    private By inputZipcode = By.xpath("//input[@id='zip']");
    private By DropdownCountry = By.xpath("//label[@for='country']/following-sibling::div");
    private By inputSearchCountry = By.xpath("//*[@id=\"contact_info\"]/div/div[2]/div[12]/div/div/div[1]/input");
    private By buttonSaveAndCreateContact = By.xpath("//button[normalize-space()='Save and create contact']");
    private By buttonSaveCustomer = By.xpath("//button[@class='btn btn-primary only-save customer-form-submiter']");

    public CustomerPage clickButtonAddNew() {
        WebUI.clickElement(buttonAddNewCustomer);
        System.out.println("click on Button Add New");
        return new CustomerPage();

    }

    public CustomerPage verifyRedirectCustomerPageSuccess() {
        if (DriverManager.getDriver().findElement(headerCustomerPage).isDisplayed()) {
            System.out.println("tìm thấy Customer header");
        } else {
            System.out.println("Không tìm thấy Customer header");
        }
        String headerText = DriverManager.getDriver().findElement(headerCustomerPage).getText().trim();
        if (headerText.equals("Customers Summary")) {
            System.out.println("Giá trị của Header Page hiển thị đúng! Thực tế: " + headerText);
        } else {
            System.out.println("Giá trị của Header Page không đúng! Thực tế: " + headerText);
        }
        return this;
    }

    public void inputDataCustomer(String companyName) {
        WebUI.setText(inputCompany, companyName);
        WebUI.setText(inputVATNumber, "10");
        WebUI.setText(inputPhone, "123456");
        WebUI.setText(inputWebsite, "https://viettel.com.vn");
        WebUI.clickElement(dropDownGroup);
        WebUI.setText(inputSearchGroups, "gold");
        WebUI.sleep(1);
        //driver.findElement(inputSearchGroups).sendKeys(Keys.ENTER);
        //WebUI.setKey(inputSearchGroups, Keys.ENTER);
        WebUI.clickElement(DropdownCountry);
        //WebUI.setTextAndKey(inputSearchCountry,)

    }
}