package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import com.jtspringproject.JtSpringProject.models.Category;

@ExtendWith(MockitoExtension.class)
public class categoryDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private categoryDao categoryDao;

    private Session session;

    @BeforeEach
    public void setup() {
        session = org.hibernate.SessionFactory.getCurrentSession();
    }

    @Test
    public void testAddCategory() {
        // Test happy path
        String name = "Test Category";
        Category category = categoryDao.addCategory(name);
        assertEquals(name, category.getName());

        // Test null input
        assertThrows(NullPointerException.class, () -> categoryDao.addCategory(null));
    }

    @Test
    public void testGetCategories() {
        // Test happy path
        List<Category> categories = new ArrayList<>();
        Category category1 = new Category();
        category1.setName("Category 1");
        Category category2 = new Category();
        category2.setName("Category 2");
        categories.add(category1);
        categories.add(category2);
        when(sessionFactory.getCurrentSession()).thenReturn(session);
        when(session.createQuery("from CATEGORY", Category.class)).thenReturn(categories);
        List<Category> result = categoryDao.getCategories();
        assertEquals(categories, result);

        // Test empty list
        when(session.createQuery("from CATEGORY", Category.class)).thenReturn(new ArrayList<>());
        result = categoryDao.getCategories();
        assertEquals(new ArrayList<>(), result);
    }

    @Test
    public void testDeleteCategory() {
        // Test happy path
        int id = 1;
        when(sessionFactory.getCurrentSession()).thenReturn(session);
        when(session.get(Category.class, id)).thenReturn(new Category());
        when(session.delete(any(Category.class))).thenReturn(true);
        Boolean result = categoryDao.deleteCategory(id);
        assertEquals(true, result);

        // Test null category
        when(session.get(Category.class, id)).thenReturn(null);
        result = categoryDao.deleteCategory(id);
        assertEquals(false, result);

        // Test exception
        when(session.get(Category.class, id)).thenThrow(new NullPointerException());
        assertThrows(NullPointerException.class, () -> categoryDao.deleteCategory(id));
    }

    @Test
    public void testUpdateCategory() {
        // Test happy path
        int id = 1;
        String name = "Updated Category";
        when(sessionFactory.getCurrentSession()).thenReturn(session);
        when(session.get(Category.class, id)).thenReturn(new Category());
        Category category = categoryDao.updateCategory(id, name);
        assertEquals(name, category.getName());

        // Test null category
        when(session.get(Category.class, id)).thenReturn(null);
        category = categoryDao.updateCategory(id, name);
        assertEquals(null, category);

        // Test exception
        when(session.get(Category.class, id)).thenThrow(new NullPointerException());
        assertThrows(NullPointerException.class, () -> categoryDao.updateCategory(id, name));
    }

    @Test
    public void testGetCategory() {
        // Test happy path
        int id = 1;
        when(sessionFactory.getCurrentSession()).thenReturn(session);
        when(session.get(Category.class, id)).thenReturn(new Category());
        Category category = categoryDao.getCategory(id);
        assertEquals(new Category(), category);

        // Test null category
        when(session.get(Category.class, id)).thenReturn(null);
        category = categoryDao.getCategory(id);
        assertEquals(null, category);

        // Test exception
        when(session.get(Category.class, id)).thenThrow(new NullPointerException());
        assertThrows(NullPointerException.class, () -> categoryDao.getCategory(id));
    }
}