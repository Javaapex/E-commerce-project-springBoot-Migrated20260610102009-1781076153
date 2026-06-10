package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Cart;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class cartDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private cartDao cartDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(null);
    }

    @Test
    public void testAddCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession()).thenReturn(null);

        // Act
        Cart result = cartDao.addCart(cart);

        // Assert
        assertThat(result).isSameAs(cart);
    }

    @Test
    public void testAddCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> cartDao.addCart(cart));
    }

    @Test
    public void testGetCarts() {
        // Arrange
        when(sessionFactory.getCurrentSession().createQuery("from CART", Cart.class).list()).thenReturn(List.of(new Cart()));

        // Act
        List<Cart> result = cartDao.getCarts();

        // Assert
        assertThat(result).isNotNull().hasSize(1);
    }

    @Test
    public void testGetCartsEmpty() {
        // Arrange
        when(sessionFactory.getCurrentSession().createQuery("from CART", Cart.class).list()).thenReturn(List.of());

        // Act
        List<Cart> result = cartDao.getCarts();

        // Assert
        assertThat(result).isNotNull().isEmpty();
    }

    @Test
    public void testUpdateCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession()).thenReturn(null);

        // Act
        cartDao.updateCart(cart);

        // Assert
        // No assertion needed as update is not expected to return anything
    }

    @Test
    public void testUpdateCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> cartDao.updateCart(cart));
    }

    @Test
    public void testDeleteCart() {
        // Arrange
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession()).thenReturn(null);

        // Act
        cartDao.deleteCart(cart);

        // Assert
        // No assertion needed as delete is not expected to return anything
    }

    @Test
    public void testDeleteCartNull() {
        // Arrange
        Cart cart = null;

        // Act and Assert
        assertThrows(NullPointerException.class, () -> cartDao.deleteCart(cart));
    }
}