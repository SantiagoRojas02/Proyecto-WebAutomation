package com.saucedemo.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

public class PurchaseTest extends BaseTest{


    //Login
    private void login(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();
    }

    @Test
    public void purchaseProductTest() {
        //Login con un usuario válido
        login("standard_user", "secret_sauce");

        //Seleccionar el primer producto con ClassName "Inventory_item_name"
        driver.findElement(By.className("inventory_item_name")).click();

        //Agregar producto
        driver.findElement(By.className("shopping_cart_link")).click();

        //Ir al carrito
        driver.findElement(By.className("shopping_cart_link")).click();

        //Driver de JavaScript necesario para desplazarse en la pantalla
        JavascriptExecutor js = (JavascriptExecutor) driver;


        //Localiza el elemento del botón de checkout
        WebElement checkoutBtn = driver.findElement(By.id("checkout"));


        //Desplaza la vista al elemento checkout
        js.executeScript("arguments[0].scrollIntoView(true);", checkoutBtn);


        driver.findElement(By.id("checkout")).click();
        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);

        //Rellenar campo FirstName
        driver.findElement(By.id("first-name")).sendKeys("Diego");

        //Rellenar campo LastName
        driver.findElement(By.id("last-name")).sendKeys("Salazar");

        //Rellenar campo PostalCode
        driver.findElement(By.id("postal-code")).sendKeys("11111");

        // Botón continuar
        driver.findElement(By.id("continue")).click();

        driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);

        // Finalizar la compra
        driver.findElement(By.id("finish")).click();

        // Verificar que la compra se realizó correctamente
        String successMessage = driver.findElement(By.className("complete-header")).getText();
        Assert.assertEquals(successMessage, "Thank you for your order!");
    }




}
