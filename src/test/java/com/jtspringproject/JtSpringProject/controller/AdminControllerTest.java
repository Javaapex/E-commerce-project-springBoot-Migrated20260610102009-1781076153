package com.jtspringproject.JtSpringProject.controller;

.jtspringproject.JtSpringProject.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;

import com.jtspringproject.JtSpringProject.models.Category;
import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.models.User;
import com.jtspringproject.JtSpringProject.services.categoryService;
import com.jtspringproject.JtSpringProject.services.productService;
import com.jtspringproject.JtSpringProject.services.userService;

@ExtendWith(MockitoExtension.class)
public class AdminControllerTest {

    @Mock
    private userService userService;

    @Mock
    private categoryService categoryService;

    @Mock
    private productService productService;

    @InjectMocks
    private AdminController adminController;

    @BeforeEach
    public void setup() {
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken("username", "password"));
    }

    @Test
    public void testIndex() {
        Model model = new Model();
        String result = adminController.index(model);
        assertEquals("index", result);
    }

    @Test
    public void testIndexWithNullModel() {
        String result = adminController.index(null);
        assertEquals("index", result);
    }

    @Test
    public void testAdminLogin() {
        ModelAndView modelAndView = adminController.adminLogin("true");
        assertEquals("adminlogin", modelAndView.getViewName());
        assertEquals("Invalid username or password. Please try again.", modelAndView.getModel().get("msg"));
    }

    @Test
    public void testAdminLoginWithoutError() {
        ModelAndView modelAndView = adminController.adminLogin(null);
        assertEquals("adminlogin", modelAndView.getViewName());
        assertEquals(null, modelAndView.getModel().get("msg"));
    }

    @Test
    public void testAdminHome() {
        ModelAndView modelAndView = adminController.adminHome();
        assertEquals("adminHome", modelAndView.getViewName());
        assertEquals("username", modelAndView.getModel().get("admin"));
    }

    @Test
    public void testGetCategories() {
        List<Category> categories = new ArrayList<>();
        when(categoryService.getCategories()).thenReturn(categories);
        ModelAndView modelAndView = adminController.getCategories();
        assertEquals("categories", modelAndView.getViewName());
        assertEquals(categories, modelAndView.getModel().get("categories"));
    }

    @Test
    public void testAddCategory() {
        when(categoryService.addCategory(any())).thenReturn(true);
        String result = adminController.addCategory("categoryname");
        assertEquals("redirect:categories", result);
    }

    @Test
    public void testDeleteCategory() {
        when(categoryService.deleteCategory(any())).thenReturn(true);
        String result = adminController.deleteCategory(1);
        assertEquals("redirect:categories", result);
    }

    @Test
    public void testUpdateCategory() {
        when(categoryService.updateCategory(any(), any())).thenReturn(true);
        String result = adminController.updateCategory(1, "categoryname");
        assertEquals("redirect:categories", result);
    }

    @Test
    public void testGetProducts() {
        List<Product> products = new ArrayList<>();
        when(productService.getProducts()).thenReturn(products);
        ModelAndView modelAndView = adminController.getProducts();
        assertEquals("products", modelAndView.getViewName());
        assertEquals(products, modelAndView.getModel().get("products"));
    }

    @Test
    public void testGetProductsEmpty() {
        List<Product> products = new ArrayList<>();
        products.add(null);
        when(productService.getProducts()).thenReturn(products);
        ModelAndView modelAndView = adminController.getProducts();
        assertEquals("products", modelAndView.getViewName());
        assertEquals("No products are available", modelAndView.getModel().get("msg"));
    }

    @Test
    public void testAddProduct() {
        when(categoryService.getCategories()).thenReturn(new ArrayList<>());
        ModelAndView modelAndView = adminController.addProduct();
        assertEquals("productsAdd", modelAndView.getViewName());
    }

    @Test
    public void testAddProductWithNullCategory() {
        when(categoryService.getCategories()).thenReturn(null);
        assertThrows(NullPointerException.class, () -> adminController.addProduct());
    }

    @Test
    public void testAddProductWithEmptyCategory() {
        when(categoryService.getCategories()).thenReturn(new ArrayList<>());
        when(productService.addProduct(any())).thenReturn(true);
        String result = adminController.addProduct("name", 1, 10, 10, 10, "description", "image");
        assertEquals("redirect:products", result);
    }

    @Test
    public void testUpdateProduct() {
        when(productService.updateProduct(any(), any())).thenReturn(true);
        String result = adminController.updateProduct(1, "name", 1, 10, 10, 10, "description", "image");
        assertEquals("redirect:products", result);
    }

    @Test
    public void testDeleteProduct() {
        when(productService.deleteProduct(any())).thenReturn(true);
        String result = adminController.removeProduct(1);
        assertEquals("redirect:products", result);
    }

    @Test
    public void testRedirectProductsPost() {
        String result = adminController.redirectProductsPost();
        assertEquals("redirect:categories", result);
    }

    @Test
    public void testGetCustomerDetail() {
        List<User> users = new ArrayList<>();
        when(userService.getUsers()).thenReturn(users);
        ModelAndView modelAndView = adminController.getCustomerDetail();
        assertEquals("displayCustomers", modelAndView.getViewName());
        assertEquals(users, modelAndView.getModel().get("customers"));
    }

    @Test
    public void testProfileDisplay() {
        User user = new User();
        when(userService.getUserByUsername(any())).thenReturn(user);
        Model model = new Model();
        String result = adminController.profileDisplay(model);
        assertEquals("updateProfile", result);
        assertEquals(user.getId(), model.asMap().get("userid"));
        assertEquals(user.getUsername(), model.asMap().get("username"));
        assertEquals(user.getEmail(), model.asMap().get("email"));
        assertEquals(user.getAddress(), model.asMap().get("address"));
    }

    @Test
    public void testUpdateUserProfile() {
        User user = new User();
        when(userService.updateUserProfile(any(), any(), any(), any(), any())).thenReturn(user);
        String result = adminController.updateUserProfile(1, "username", "email", "password", "address");
        assertEquals("redirect:index", result);
    }

    @Test
    public void testUpdateUserProfileWithNullUser() {
        when(userService.updateUserProfile(any(), any(), any(), any(), any())).thenReturn(null);
        String result = adminController.updateUserProfile(1, "username", "email", "password", "address");
        assertEquals("redirect:index", result);
    }
}