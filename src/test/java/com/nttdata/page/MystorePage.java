package com.nttdata.page;

import org.openqa.selenium.By;

public class MystorePage {

    public static By navIniciarSesion = By.xpath("//*[@id=\"_desktop_user_info\"]/div/a/span");
    public static By txtCorreo = By.id("field-email");
    public static By txtContrasena = By.id("field-password");
    public static By btnIngresar = By.id("submit-login");

    //menus
    public static By btnClothes = By.xpath("//*[@id=\"category-3\"]/a");
    public static By subBtnMen = By.xpath("//*[@id=\"subcategories\"]/ul/li[1]/h5/a");


    //prdocutos
    public static By btnProducto = By.xpath("//*[@id=\"js-product-list\"]/div[1]/div/article/div/div[1]/a");
    public static By btnAumentoCantidad = By.xpath("//*[@id=\"add-to-cart-or-refresh\"]/div[2]/div/div[1]/div/span[3]/button[1]");
    public static By btnAnadirCarrito = By.xpath("//*[@id=\"add-to-cart-or-refresh\"]/div[2]/div/div[2]/button");

    //popup del carrito
    public static By popupCarrito = By.xpath("//*[@id=\"blockcart-modal\"]/div/div");
    public static By cantidadProductosPopup = By.xpath("//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[1]/div/div[2]/span[3]/strong");
    public static By precioProductoPopup = By.xpath("//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[1]/div/div[2]/p");
    public static By montoTotalPopup = By.xpath("//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[2]/div/p[4]/span[2]");
    public static By btnFinalizarCompra = By.xpath("//*[@id=\"blockcart-modal\"]/div/div/div[2]/div/div[2]/div/div/a");
    public static By tituloPaginaCarrito = By.xpath("//*[@id=\"main\"]/div/div[1]/div/div[1]/h1");


    //elementos pagina del carrito de compras
    public static By precioProductoCompra = By.xpath("//*[@id=\"main\"]/div/div[1]/div/div[2]/ul/li/div/div[2]/div[2]/div[2]/span");
    public static By cantidadTotalCompra = By.xpath("//*[@id=\"cart-subtotal-products\"]/span[1]");
    public static By montoTotalCompra = By.xpath("//*[@id=\"main\"]/div/div[2]/div[1]/div[1]/div[2]/div[2]/span[2]");




    public static By montoTotalPopuasp = By.xpath("");










}
