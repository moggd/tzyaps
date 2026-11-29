package ua.kpi.tzyapz.personal.ui;

import static org.junit.jupiter.api.Assertions.*;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

import java.time.Duration;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

@Tag("ui")
class OrangeHrmUiTest {
    private static final String DEMO = "https://opensource-demo.orangehrmlive.com";
    private static final By USERNAME = By.name("username");
    private static final By PASSWORD = By.name("password");
    private static final By SUBMIT = By.cssSelector("button[type='submit']");
    private static final By DASHBOARD = By.xpath("//h6[normalize-space()='Dashboard']");
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    void openLogin() {
        ChromeOptions options = new ChromeOptions();
        if (!Boolean.getBoolean("ui.visible")) {
            options.addArguments("--headless=new");
        }
        options.addArguments("--window-size=1440,960", "--lang=en");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        driver.get(DEMO);
        visible(USERNAME);
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }

    private WebElement visible(By locator) {
        return wait.until(visibilityOfElementLocated(locator));
    }

    private void click(By locator) {
        wait.until(elementToBeClickable(locator)).click();
    }

    private static By button(String text) {
        return By.xpath("//button[normalize-space()='" + text + "']");
    }

    private static By fieldGroup(String label) {
        return By.xpath("//div[contains(@class,'oxd-input-group')][.//label[normalize-space()='" + label + "']]");
    }

    private String displayedCredential(String label) {
        String text = visible(By.xpath("//p[starts-with(normalize-space(),'" + label + " :')]")).getText();
        return text.substring(text.indexOf(':') + 1).trim();
    }

    private void signIn() {
        signIn(displayedCredential("Username"), displayedCredential("Password"));
    }

    private void signIn(String username, String password) {
        visible(USERNAME).sendKeys(username);
        visible(PASSWORD).sendKeys(password);
        click(SUBMIT);
        visible(DASHBOARD);
    }

    private void signOut() {
        click(By.cssSelector(".oxd-userdropdown-tab"));
        click(By.linkText("Logout"));
        visible(USERNAME);
        assertTrue(driver.getCurrentUrl().endsWith("/auth/login"));
    }

    private void addUser() {
        signIn();
        click(By.linkText("Admin"));
        click(button("Add"));
        visible(fieldGroup("User Role"));
    }

    @Test
    @DisplayName("TC-001 · F-10, GUI-10, GUI-30 · Вхід адміністратора та вихід")
    void validLoginAndLogout() {
        assertAll("Форма входу",
                () -> assertTrue(visible(By.cssSelector(".orangehrm-login-branding img")).isDisplayed()),
                () -> assertEquals("Username", visible(USERNAME).getAttribute("placeholder")),
                () -> assertEquals("password", visible(PASSWORD).getAttribute("type")),
                () -> assertEquals("Password", visible(PASSWORD).getAttribute("placeholder")),
                () -> assertEquals("Login", visible(SUBMIT).getText().trim()));
        signIn();
        assertTrue(driver.getCurrentUrl().endsWith("/dashboard/index"));
        for (String module : List.of("PIM", "Leave", "Time", "Recruitment", "My Info", "Admin")) {
            assertTrue(visible(By.linkText(module)).isDisplayed(), module);
        }
        signOut();
    }

    @Test
    @DisplayName("TC-002 · F-20 · Відмова у вході з неправильним паролем")
    void invalidPassword() {
        visible(USERNAME).sendKeys(displayedCredential("Username"));
        visible(PASSWORD).sendKeys("wrongpass123");
        click(SUBMIT);
        assertEquals("Invalid credentials", visible(By.cssSelector("[role='alert'] p")).getText());
        assertAll("Форма залишається доступною",
                () -> assertTrue(driver.getCurrentUrl().endsWith("/auth/login")),
                () -> assertTrue(visible(SUBMIT).isDisplayed()));
    }

    @Test
    @DisplayName("TC-004 · F-30 · Username із чотирьох символів")
    void usernameBelowMinimum() {
        addUser();
        By group = fieldGroup("Username");
        visible(group).findElement(By.cssSelector("input")).sendKeys("usr4", Keys.TAB);
        click(SUBMIT);
        wait.until(textToBePresentInElementLocated(group, "Should be at least 5 characters"));
        assertTrue(driver.getCurrentUrl().endsWith("/admin/saveSystemUser"));
        signOut();
    }

    @Test
    @DisplayName("TC-009 · F-60 · Вкладки профілю працівника")
    void employeeProfileTabs() {
        signIn();
        click(By.linkText("My Info"));
        for (String tab : List.of("Personal Details", "Contact Details", "Emergency Contacts", "Dependents",
                "Immigration", "Job", "Salary", "Report-to", "Qualifications", "Memberships")) {
            assertTrue(visible(By.linkText(tab)).isDisplayed(), tab);
        }
        for (String tab : List.of("Personal Details", "Contact Details", "Job")) {
            click(By.linkText(tab));
            String heading = tab.equals("Job") ? "Job Details" : tab;
            visible(By.xpath("//h6[normalize-space()='" + heading + "']"));
        }
        signOut();
    }

    @Test
    @DisplayName("TC-020 · GUI-40, U-10 · Порожня форма додавання працівника")
    void employeeNameRequired() {
        signIn();
        click(By.linkText("PIM"));
        click(By.linkText("Add Employee"));
        WebElement label = visible(By.xpath("//label[normalize-space()='Employee Full Name']"));
        String marker = (String) ((JavascriptExecutor) driver).executeScript(
                "return getComputedStyle(arguments[0],'::after').content", label);
        assertTrue(label.getText().contains("*") || (marker != null && marker.contains("*")), "Видима зірочка обов'язкової групи");
        click(SUBMIT);
        for (String field : List.of("firstName", "lastName")) {
            By warning = By.xpath("//input[@name='" + field + "']/ancestor::div[contains(@class,'oxd-input-group')][1]"
                    + "//span[normalize-space()='Required']");
            assertEquals("Required", visible(warning).getText());
        }
        assertTrue(driver.getCurrentUrl().endsWith("/pim/addEmployee"));
        signOut();
    }

    @Test
    @DisplayName("TC-032 · GUI-40, U-10 · Порожня форма входу")
    void emptyLoginFieldsAreRequired() {
        click(SUBMIT);
        for (String name : List.of("username", "password")) {
            By required = By.xpath("//input[@name='" + name
                    + "']/ancestor::div[contains(@class,'oxd-input-group')][1]//span[normalize-space()='Required']");
            assertEquals("Required", visible(required).getText(), name);
        }
        assertTrue(driver.getCurrentUrl().endsWith("/auth/login"));
    }

    @Test
    @EnabledIfEnvironmentVariable(named = "ORANGEHRM_ESS_USERNAME", matches = ".+")
    @DisplayName("TC-010 / GUI-70 · контроль форми Apply Leave без подання")
    void leaveApplicationFormForOwnEmployee() {
        String password = System.getenv("ORANGEHRM_ESS_PASSWORD");
        assertTrue(password != null && !password.isBlank(), "Потрібен пароль власного ESS");
        signIn(System.getenv("ORANGEHRM_ESS_USERNAME"), password);
        click(By.linkText("Leave"));
        click(By.xpath("//*[self::a or self::button][normalize-space()='Apply']"));
        visible(By.xpath("//h6[normalize-space()='Apply Leave']"));
        visible(fieldGroup("Leave Type")).findElement(By.cssSelector(".oxd-select-text")).click();
        click(By.xpath("(//*[@role='option'][normalize-space()!='-- Select --'])[1]"));
        wait.until(textMatches(fieldGroup("Leave Balance"), java.util.regex.Pattern.compile("\\d+\\.\\d{2}\\s+Day\\(s\\)")));
        for (String field : List.of("From Date", "To Date", "Comments")) {
            assertTrue(visible(fieldGroup(field)).isDisplayed(), field);
        }
        assertTrue(visible(button("Apply")).isDisplayed());
        signOut();
    }
}
