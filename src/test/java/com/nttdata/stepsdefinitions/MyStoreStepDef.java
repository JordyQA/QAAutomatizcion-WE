package com.nttdata.stepsdefinitions;

import com.nttdata.page.MystorePage;
import com.nttdata.steps.InventorySteps;
import com.nttdata.steps.MystoreLoginStep;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;
import static com.nttdata.core.DriverManager.screenShot;

public class MyStoreStepDef {

    private WebDriver driver;
    private MystoreLoginStep mystoreLogStep;

    private InventorySteps inventorySteps(WebDriver driver){
        return new InventorySteps(driver);
    }

    @Given("estoy en la página de la tienda")
    public void estoyEnLaPáginaDeLaTienda() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store");
        screenShot();
    }

    @And("voy a la pantalla de login desde el home")
    public void voyALaPantallaDeLoginDesdeElHome() {
        mystoreLogStep = new MystoreLoginStep(driver);
        mystoreLogStep.clickPaginaLogin();
        screenShot();
    }

    @And("me logueo con mi usuario {string} y clave {string}")
    public void meLogueoConMiUsuarioYClave(String usuario, String contrasena) {
        mystoreLogStep = new MystoreLoginStep(driver);
        mystoreLogStep.escribirCorreo(usuario);
        mystoreLogStep.escribirContrasena(contrasena);
        screenShot();
        mystoreLogStep.clickBotonIniciarSesion();
    }

    @When("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String arg0, String arg1) {
        mystoreLogStep.categoriaClothes();
        screenShot();
        mystoreLogStep.subCategoriaMen();
        screenShot();
    }

    @And("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        mystoreLogStep.agregarProductosAlCarrito(cantidad);
        screenShot();
    }

    @Then("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmaciónDelProductoAgregado() {
        mystoreLogStep.validacionProductoAgregado();
        screenShot();
    }

    @And("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        mystoreLogStep.validacionCalculoPrecios();

    }

    @When("finalizo la compra")
    public void finalizoLaCompra() {
        this.driver.findElement(MystorePage.btnFinalizarCompra).click();
        System.out.println("Finalizar Compra nos lleva al carrito de compras");
    }

    @Then("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        String title = this.driver.findElement(MystorePage.tituloPaginaCarrito).getText();

        if (title.equals("CARRITO")) {
            System.out.println("El título de la página es correcto: " + title);
        } else {
            Assertions.assertEquals("Los títulos de la pagina no coinciden: ", "CARRITO",title);
        }

    }

    @And("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        mystoreLogStep.comprobarPrecioEnCarrito();
        screenShot();
    }


}
