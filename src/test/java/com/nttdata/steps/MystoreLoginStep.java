package com.nttdata.steps;

import com.nttdata.page.MystorePage;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MystoreLoginStep {

    private WebDriver driver;
    private int cantProductos;


    public MystoreLoginStep(WebDriver driver) {
        this.driver = driver;
    }

    //damos click en el iniciar sesion del navegador
    public void clickPaginaLogin() {
        this.driver.findElement(MystorePage.navIniciarSesion).click();
    }

    //escribimos el correo
    public void escribirCorreo(String usuario) {
        WebElement txtCorreoEle = driver.findElement(MystorePage.txtCorreo);
        txtCorreoEle.sendKeys(usuario);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(444));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.visibilityOfElementLocated(MystorePage.btnIngresar));

    }

    //escribimos la contraseña
    public void escribirContrasena(String contrasena) {
        this.driver.findElement(MystorePage.txtContrasena).sendKeys(contrasena);
    }

    //damos click en el boton ingresar
    public void clickBotonIniciarSesion() {
        this.driver.findElement(MystorePage.btnIngresar).click();
    }

    public void categoriaClothes() {
        this.driver.findElement(MystorePage.btnClothes).click();
    }


    public void subCategoriaMen() {
        this.driver.findElement(MystorePage.subBtnMen).click();
    }


    public void agregarProductosAlCarrito(int cantidad) {
        this.cantProductos = cantidad;
        this.driver.findElement(MystorePage.btnProducto).click();
        for (int i = 0; i < cantidad - 1; i++) {
            this.driver.findElement(MystorePage.btnAumentoCantidad).click();
        }
        this.driver.findElement(MystorePage.btnAnadirCarrito).click();
    }


    public void validacionProductoAgregado() {
        //valiadmos que salga el popup del carrito para la captura
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(MystorePage.popupCarrito));
        Assert.assertTrue(driver.findElement(MystorePage.popupCarrito).isDisplayed());

        //validamos la catidad de producto
        int cantidaActualProductosPopup = Integer.parseInt(this.driver.findElement(MystorePage.cantidadProductosPopup).getText());

        if (cantProductos == cantidaActualProductosPopup) {
            System.out.println("Las cantidades son iguales");
        }else{
            Assert.assertEquals("Las Cantidades no son iguales",cantProductos,cantidaActualProductosPopup);
        }

    }

    public void validacionCalculoPrecios() {

        String precioProducto = this.driver.findElement(MystorePage.precioProductoPopup).getText();
        String precioNumerico = precioProducto.replaceAll("[^0-9.,]", "");
        double precio = Double.parseDouble(precioNumerico);

        String montoTotal = this.driver.findElement(MystorePage.montoTotalPopup).getText();
        String montoNumerico = montoTotal.replaceAll("[^0-9.,]", "");
        double monto = Double.parseDouble(montoNumerico);

        double montoEsperado = cantProductos * precio;

        if(montoEsperado == monto){
            System.out.println("El calculo es correcto");
        } else {
            Assert.assertEquals("El monto no coincide no son iguales",montoEsperado,monto);
        }
    }


    public void comprobarPrecioEnCarrito() {
        String precioProducto = this.driver.findElement(MystorePage.precioProductoCompra).getText();
        String precioNumerico = precioProducto.replaceAll("[^0-9.,]", "");
        double precio = Double.parseDouble(precioNumerico);

        String montoTotal = this.driver.findElement(MystorePage.montoTotalCompra).getText();
        String montoNumerico = montoTotal.replaceAll("[^0-9.,]", "");
        double monto = Double.parseDouble(montoNumerico);

        String textoCompleto = driver.findElement(MystorePage.cantidadTotalCompra).getText();
        String soloNumero = textoCompleto.replaceAll("[^0-9]", "");
        int cantidadArticulos = Integer.parseInt(soloNumero);

        double montoEsperado = cantidadArticulos * precio;

        if(montoEsperado == monto){
            System.out.println("El calculo es correcto");
        } else {
            Assert.assertEquals("El monto no coincide no son iguales",montoEsperado,monto);
        }
    }
}
