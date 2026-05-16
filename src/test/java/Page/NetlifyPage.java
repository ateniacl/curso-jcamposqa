package Page;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NetlifyPage {
    private WebDriver driver;
    private WebDriverWait wait;

    //CONSTRUCTOR
    public NetlifyPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@id='email']")
    private WebElement emailField;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@id='submitLoginBtn']")
    private WebElement loginButton;

    public void ingresoPaginaWeb(String web) {
        driver.get(web);
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void ingresarCredencialesValidas(String email, String password) {
        emailField.sendKeys(email);
        passwordField.sendKeys(password);
    }

    public void clickBtnLogin() {
        loginButton.click();
    }

    public boolean isVisibleH2(String text) {
        By selector = By.xpath("//h2[contains(text(),'" + text + "')]");
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(selector));
        return element.isDisplayed();
    }

    public void cerrarBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}