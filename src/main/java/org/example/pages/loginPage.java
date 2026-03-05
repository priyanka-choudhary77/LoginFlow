package org.example.pages;

import com.microsoft.playwright.Page;

public class loginPage {
    private final Page page;

    private final String emailInput = "#email";
    private final String passwordInput = "#password";
    private final String loginBtn = "button[type='submit']";
    private final String errorMessage = ".error-message";

    public loginPage(Page page) {
        this.page = page;
    }

    public void login(String email, String pass) {
        page.fill(emailInput, email);
        page.fill(passwordInput, pass);
        page.click(loginBtn);
    }

    public String getErrorMessage() {
        return page.textContent(errorMessage);
    }
}