package Bai49_ParallelExecutionPOM.test;

import Bai49_ParallelExecutionPOM.pages.CustomerPage;
import Bai49_ParallelExecutionPOM.pages.DashboardPage;
import Bai49_ParallelExecutionPOM.pages.LoginPage;
import com.viettester.constants.ConfigData;
import common.BaseTest;
import org.testng.annotations.Test;

public class CustomerTest extends BaseTest {
    LoginPage loginPage;
    DashboardPage dashboardPage;
    CustomerPage customerPage;
    private String CUSTOMER_NAME = "Viettel A1";

    @Test
    public void testAddNewCustomer() {
        loginPage = new LoginPage();
        dashboardPage = loginPage.loginCRM(ConfigData.EMAIL, ConfigData.PASSWORD);
        loginPage.verifyLoginSuccess();

        customerPage = dashboardPage.clickMenuCustomer();

        customerPage.verifyRedirectCustomerPageSuccess();
        customerPage.clickButtonAddNew();
        customerPage.inputDataCustomer(CUSTOMER_NAME);


    }
}
