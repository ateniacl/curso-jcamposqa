package StepDefinitions;

import Page.NetlifyPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NetlifyDefinition {

    private final NetlifyPage netlifyPage;
    private WebDriver driver;

    public NetlifyDefinition() {
        this.driver = new ChromeDriver();
        this.netlifyPage = new NetlifyPage(driver);
    }

    @Given("ingreso a la pagina web Netlify {string}")
    public void ingresoALaPaginaWebNetlify(String web) {
        netlifyPage.ingresoPaginaWeb(web);
        netlifyPage.maximizeWindow();
    }

    @When("el usuario ingresa correo electronico valido {string} y una contrasena {string} correcta")
    public void elUsuarioIngresaCorreoElectronicoValidoYUnaContrasenaCorrecta(String email, String password) {
        netlifyPage.ingresarCredencialesValidas(email, password);
    }

    @And("hace clic en el boton de inicio de sesion")
    public void haceClicEnElBotonDeInicioDeSesion() {
        netlifyPage.clickBtnLogin();
    }

    @Then("el usuario es redirigido a {string}")
    public void elUsuarioEsRedirigidoA(String text) throws InterruptedException {
        Thread.sleep(3000); // Espera para asegurar que la página se haya cargado "DEMOSTRATIVO"
        netlifyPage.isVisibleH2(text);
    }

    @And("se cierra sesion navegador")
    public void seCierraSesionNavegador() {
        netlifyPage.cerrarBrowser();
    }
}