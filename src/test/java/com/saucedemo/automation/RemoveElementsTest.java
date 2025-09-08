package com.saucedemo.automation;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.concurrent.TimeUnit;

public class RemoveElementsTest extends BaseTest {

    @Test
    public void removeElementsTest() {
        //Login
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        //Agregar 3 elementos al carrito
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();

        //Navegar al carrito
        driver.findElement(By.className("shopping_cart_link")).click();

        //Remover los 3 elementos
        driver.findElement(By.id("remove-sauce-labs-backpack")).click();
        driver.findElement(By.id("remove-sauce-labs-bike-light")).click();
        driver.findElement(By.id("remove-sauce-labs-bolt-t-shirt")).click();

        //Verificar que el carrito esté vacío
        String cartCount = driver.findElement(By.className("shopping_cart_link")).getText();
        Assert.assertEquals(cartCount, "");
    }
}