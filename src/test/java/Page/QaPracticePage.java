package Page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class QaPracticePage {

    WebDriver driver;

    public QaPracticePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='Login - Shop']")
    WebElement lblLogin;

    public void ingresarPaginaWeb(String link) {
        driver.get(link);
    }

    public boolean esVisibleLabel() {
        return lblLogin.isDisplayed();
    }

    public boolean esVisibleLabelVariable(String textoVariable) {
        By selector = By.xpath("//h2[normalize-space(text())='" + textoVariable + "']");
        WebElement element = driver.findElement(selector);
        return element.isDisplayed();
    }
}
