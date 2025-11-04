package test;

import static test.alert_popup_test.handleAlerts;
import static test.login_test.verifyLogin;
import static test.mouse_test.mousetest;
import static test.sel_test.web_test;

public class main_test {
    public static void main(String[] args) throws InterruptedException {
        web_test();
        verifyLogin();
        mousetest();

        handleAlerts();
    }

}
