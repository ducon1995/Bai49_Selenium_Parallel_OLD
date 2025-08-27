package Bai49_ParallelExecutionPOM.test;

import Bai49_ParallelExecutionPOM.pages.DashboardPage;
import Bai49_ParallelExecutionPOM.pages.LoginPage;
import common.BaseTest;
import org.testng.annotations.Test;

public class DashboardTest extends BaseTest {

    LoginPage loginPage;
    DashboardPage dashboardPage;

    @Test
    public void testOpenCustomerPage() {
//        loginPage = new LoginPage(driver);
//        loginPage.loginCRM("admin@example.com", "123456");
//        loginPage.verifyLoginSuccess();
//
//        dashboardPage = new DashboardPage(driver);
//        dashboardPage.clickMenuCustomer();
        loginPage = new LoginPage();
        dashboardPage = loginPage.loginCRM("admin@example.com", "123456");
        loginPage.verifyLoginSuccess();
        dashboardPage.clickMenuCustomer();
    }

    @Test
    public void testLogut() {
        loginPage = new LoginPage();
        dashboardPage = loginPage.loginCRM("admin@example.com", "123456");
        loginPage.verifyLoginSuccess();
        dashboardPage.logout();
        loginPage.verifyRedirectLoginPage();


    }
}
