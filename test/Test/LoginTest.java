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
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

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
    public void testValidCredential() {
        assertTrue("Valid Credential", testLogin.checkCredentials("ice@ice.com", "Line@123"));
        assertTrue("Valid Credential", testLogin.checkCredentials("quinn@ice.com", "Line@123"));

    }

    @Test
    public void testInvalidCredential() {
        assertFalse("Invalid Credential", testLogin.checkCredentials("tom@ice.com", "Line@123"));
        assertFalse("Invalid Credential", testLogin.checkCredentials("ice@ice.com", "2@123"));
    }

    //    @Test
    //    public void testGetRole(){
    //        assertEquals("Developer", testLogin.getRoleName("ice@ice.com"));
    //        assertEquals("Reporter", testLogin.getRoleName("quinn@ice.com"));
    //    }
}
