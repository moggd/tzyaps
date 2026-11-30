package ua.kpi.tzyapz.personal.ui;

import static org.junit.jupiter.api.Assertions.*;
import static org.openqa.selenium.support.ui.ExpectedConditions.*;

import java.time.Duration;
import java.util.UUID;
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

    private String createOwnEmployee() {
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        click(By.linkText("PIM"));
        click(By.linkText("Add Employee"));
        visible(By.name("firstName")).sendKeys("KpiC");
        visible(By.name("lastName")).sendKeys(suffix);
        WebElement employeeId = visible(fieldGroup("Employee Id")).findElement(By.tagName("input"));
        int oldLength = employeeId.getDomProperty("value").length();
        employeeId.sendKeys(Keys.ARROW_RIGHT.toString().repeat(oldLength),
                Keys.BACK_SPACE.toString().repeat(oldLength), suffix);
        assertEquals(suffix, employeeId.getDomProperty("value"), "Ідентифікатор синтетичного працівника");
        click(SUBMIT);
        wait.until(d -> d.getCurrentUrl().contains("/pim/viewPersonalDetails/")
                || !validationErrors().isEmpty());
        assertTrue(driver.getCurrentUrl().contains("/pim/viewPersonalDetails/"),
                () -> "Не створено синтетичного працівника: "
                        + validationErrors().stream().map(WebElement::getText).toList());
        return "KpiC " + suffix;
    }

    private void choose(String label, String value) {
        visible(fieldGroup(label)).findElement(By.cssSelector(".oxd-select-text")).click();
        clickOption(value);
    }

    private void clickOption(String value) {
        click(By.xpath("//*[@role='option'][normalize-space()='" + value + "']"));
    }

    private void selectEmployee(String employee) {
        field("Employee Name").sendKeys(employee);
        clickOption(employee);
    }

    private WebElement field(String label) {
        return visible(fieldGroup(label)).findElement(By.tagName("input"));
    }

    private List<WebElement> validationErrors() {
        return driver.findElements(By.cssSelector(".oxd-input-field-error-message"))
                .stream().filter(WebElement::isDisplayed).toList();
    }

    private void assertUsernameAbsent(String candidate) {
        click(By.linkText("Admin"));
        field("Username").sendKeys(candidate);
        click(button("Search"));
        visible(By.xpath("(//span[normalize-space()='No Records Found'])[1]"));
        assertTrue(driver.findElements(By.xpath(
                "//div[@role='cell'][normalize-space()='" + candidate + "']")).isEmpty());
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
        signIn();
        String employee = createOwnEmployee();
        String username = "K" + UUID.randomUUID().toString().substring(0, 3);
        assertUsernameAbsent(username);
        click(button("Add"));
        choose("User Role", "ESS");
        selectEmployee(employee);
        choose("Status", "Enabled");
        String password = "KpiC!" + UUID.randomUUID() + "7";
        field("Password").sendKeys(password);
        field("Confirm Password").sendKeys(password);
        By group = fieldGroup("Username");
        field("Username").sendKeys(username, Keys.TAB);
        click(SUBMIT);
        wait.until(textToBePresentInElementLocated(group, "Should be at least 5 characters"));
        assertTrue(driver.getCurrentUrl().endsWith("/admin/saveSystemUser"));
        List<WebElement> visibleErrors = validationErrors();
        assertEquals(1, visibleErrors.size(), "Лише Username має помилку валідації");
        assertEquals("Should be at least 5 characters", visibleErrors.get(0).getText());
        assertUsernameAbsent(username);
        signOut();
    }

    @Test
    @DisplayName("TC-009 · F-60 · Вкладки профілю працівника")
    void employeeProfileTabs() {
        signIn();
        String employee = createOwnEmployee();
        String profileUrl = driver.getCurrentUrl();
        String lastName = employee.substring("KpiC ".length());
        click(By.linkText("Employee List"));
        selectEmployee(employee);
        WebElement previousRow = visible(By.cssSelector(".oxd-table-body .oxd-table-card"));
        click(button("Search"));
        wait.until(stalenessOf(previousRow));
        click(By.xpath("//div[@role='cell'][normalize-space()='" + lastName + "']"));
        wait.until(urlToBe(profileUrl));
        wait.until(attributeToBe(By.name("firstName"), "value", "KpiC"));
        wait.until(attributeToBe(By.name("lastName"), "value", lastName));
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
    @DisplayName("TC-041 / GUI-70 · формат залишку на формі Apply Leave")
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
