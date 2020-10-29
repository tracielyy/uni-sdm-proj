/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Test;

import org.junit.After;
import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Test;
import controllers.LoginController;

/**
 *
 * @author tracy
 */

public class LoginTest {

    private LoginController testLogin;

    @Before
    public void setUp() throws Exception {
        this.testLogin = new LoginController();

    }

    @After
    public void tearDown() throws Exception {
        testLogin = null;
    }

    @Test
    public void testLogin() {
        assertEquals("Verfied", true, testLogin.checkCredentials("ice@ice.com", "Line@123"));
        assertEquals("Fail", false, testLogin.checkCredentials("tom@ice.com", "Line@123"));
        assertEquals("Fail", false, testLogin.checkCredentials("ice@ice.com", "2@123"));
        assertEquals("Verfied", true, testLogin.checkCredentials("quinn@ice.com", "Line@123"));
    }
    
//    @Test
//    public void testGetRole(){
//        assertEquals("Developer", testLogin.getRoleName("ice@ice.com"));
//        assertEquals("Reporter", testLogin.getRoleName("quinn@ice.com"));
//    }
}

