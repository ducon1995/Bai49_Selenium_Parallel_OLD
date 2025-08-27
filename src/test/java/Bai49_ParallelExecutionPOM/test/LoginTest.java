package Bai49_ParallelExecutionPOM.test;

import Bai49_ParallelExecutionPOM.pages.LoginPage;
import common.BaseTest;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    //Khai báo đối tượng class LoginPage toàn cục
    LoginPage loginPage;

    @Test
    public void testLoginCRM_Success() {
        //khởi tạo đối tượng class LoginPage để truyền giá trị driver từ BáeTest
        //Để class LoginPage nhận được giá trị driver thì mới thực thi các hàm trong class page
        loginPage = new LoginPage();

        loginPage.loginCRM("admin@example.com", "123456");
        loginPage.verifyLoginSuccess();
    }

    @Test
    public void testLoginCRM_EmailInvalid() {
        System.out.println("====testLoginCRM_EmailInvalid====");
        loginPage = new LoginPage();
        loginPage.loginCRM("admin1@example.com", "123456");
        loginPage.verifyLoginFail();
    }

    @Test
    public void testLoginCRM_PasswordInvalid() {
        System.out.println("====testLoginCRM_PasswordInvalid====");
        loginPage = new LoginPage();
        loginPage.loginCRM("admin@example.com", "123");
        loginPage.verifyLoginFail();

    }
}
