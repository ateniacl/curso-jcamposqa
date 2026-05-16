package StepDefinitions;

import Page.NetlifyPage;
import Page.QaPracticePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class QaPracticeDefinition {

    QaPracticePage qaPracticePage;
    WebDriver driver;
    NetlifyPage netlifyPage;

     public QaPracticeDefinition() {
         this.driver = new ChromeDriver();
         this.qaPracticePage = new QaPracticePage(driver);
         this.netlifyPage = new NetlifyPage(driver);
    }

    @Given("ingreso a la pagina web QA practice {string}")
    public void ingresoALaPaginaWebQAPractice(String url) {
         qaPracticePage.ingresarPaginaWeb(url);
         netlifyPage.maximizeWindow();
    }

    @And("se valida visualizacion de elemento")
    public void seValidaVisualizacionDeElemento() {
        qaPracticePage.esVisibleLabel();
    }

    @And("se valida visualizacion de elemento por variable {string}")
    public void seValidaVisualizacionDeElementoPorVariable(String variable) {
        Assert.assertFalse("El elemento login es visible", qaPracticePage.esVisibleLabelVariable(variable));
        //qaPracticePage.esVisibleLabelVariable(variable);
    }
}
