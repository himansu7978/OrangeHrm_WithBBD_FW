package org.demoOrangeHRM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends  BasePage{

    private final By dashboardHeader = By.className("oxd-topbar-header-title");
    private final By adminMenu = By.xpath("//span[text()='Admin']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderTitle() {
        return getText(dashboardHeader);
    }

    public void navigateToAdminModule() {
        click(adminMenu);
    }
}
