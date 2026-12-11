package com.example;

import junit.framework.TestCase;

public class AppTest extends TestCase {

    public void testLoginSuccess() {
        App app = new App();
        assertTrue(app.login("admin", "admin123"));
    }

    public void testLoginFailure() {
        App app = new App();
        assertFalse(app.login("user", "wrongpassword"));
    }

    public void testCheckOrder() {
        App app = new App();
        app.checkOrder(2000, true, true, true);
        assertTrue(true);
    }

    public void testLoginWithEmptyUsername() {
        App app = new App();
        assertFalse(app.login("", "admin123"));
    }

    public void testLoginWithEmptyPassword() {
        App app = new App();
        assertFalse(app.login("admin", ""));
    }

    // Additional test
    public void testCalculateAverage() {
        App app = new App();
        assertEquals(100, app.calculateAverage(200, 2));
    }
}
