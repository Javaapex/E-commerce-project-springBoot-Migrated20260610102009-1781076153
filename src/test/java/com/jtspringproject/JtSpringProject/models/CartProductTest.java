package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.models.Cart;
import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.models.CartProductId;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CartProductTest {

    @Mock
    private Cart cart;

    @Mock
    private Product product;

    @InjectMocks
    private CartProduct cartProduct;

    @BeforeEach
    void setup() {
        cartProduct = new CartProduct();
    }

    @Test
    void testDefaultConstructor() {
        assertThat(cartProduct).isNotNull();
        assertThat(cartProduct.getId()).isNull();
        assertThat(cartProduct.getCart()).isNull();
        assertThat(cartProduct.getProduct()).isNull();
    }

    @Test
    void testConstructorWithCartAndProduct() {
        when(cart.getId()).thenReturn(1L);
        when(product.getId()).thenReturn(2L);
        cartProduct = new CartProduct(cart, product);
        assertThat(cartProduct).isNotNull();
        assertThat(cartProduct.getId()).isNotNull();
        assertThat(cartProduct.getCart()).isSameAs(cart);
        assertThat(cartProduct.getProduct()).isSameAs(product);
    }

    @Test
    void testGetCart() {
        when(cartProduct.getCart()).thenReturn(cart);
        assertThat(cartProduct.getCart()).isSameAs(cart);
    }

    @Test
    void testSetCart() {
        Cart newCart = new Cart();
        cartProduct.setCart(newCart);
        assertThat(cartProduct.getCart()).isSameAs(newCart);
    }

    @Test
    void testGetProduct() {
        when(cartProduct.getProduct()).thenReturn(product);
        assertThat(cartProduct.getProduct()).isSameAs(product);
    }

    @Test
    void testSetProduct() {
        Product newProduct = new Product();
        cartProduct.setProduct(newProduct);
        assertThat(cartProduct.getProduct()).isSameAs(newProduct);
    }

    @Test
    void testSetProductNull() {
        assertThrows(NullPointerException.class, () -> cartProduct.setProduct(null));
    }
}