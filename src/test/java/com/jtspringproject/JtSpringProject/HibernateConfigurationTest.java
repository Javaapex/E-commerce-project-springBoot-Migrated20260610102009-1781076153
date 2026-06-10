package com.jtspringproject.JtSpringProject;

.jtspringproject.JtSpringProject;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Properties;

@ExtendWith(MockitoExtension.class)
public class HibernateConfigurationTest {

    @Mock
    private Properties hibernateProperties;

    @Mock
    private DriverManagerDataSource dataSource;

    @InjectMocks
    private HibernateConfiguration hibernateConfiguration;

    @BeforeEach
    public void setup() {
        when(hibernateProperties.put("hibernate.dialect", any(String.class))).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.show_sql", any(String.class))).thenReturn(hibernateProperties);
        when(hibernateProperties.put("hibernate.hbm2ddl.auto", any(String.class))).thenReturn(hibernateProperties);
        when(dataSource.setDriverClassName(any(String.class))).thenReturn(dataSource);
        when(dataSource.setUrl(any(String.class))).thenReturn(dataSource);
        when(dataSource.setUsername(any(String.class))).thenReturn(dataSource);
        when(dataSource.setPassword(any(String.class))).thenReturn(dataSource);
    }

    @Test
    public void testDataSource() {
        String DRIVER = "com.mysql.cj.jdbc.Driver";
        String URL = "jdbc:mysql://localhost:3306/test";
        String USERNAME = "test";
        String PASSWORD = "test";

        when(hibernateConfiguration.DRIVER).thenReturn(DRIVER);
        when(hibernateConfiguration.URL).thenReturn(URL);
        when(hibernateConfiguration.USERNAME).thenReturn(USERNAME);
        when(hibernateConfiguration.PASSWORD).thenReturn(PASSWORD);

        DataSource dataSource = hibernateConfiguration.dataSource();

        assertEquals(DRIVER, dataSource.getDriverClassName());
        assertEquals(URL, dataSource.getUrl());
        assertEquals(USERNAME, dataSource.getUsername());
        assertEquals(PASSWORD, dataSource.getPassword());
    }

    @Test
    public void testSessionFactory() {
        String PACKAGES_TO_SCAN = "com.jtspringproject.JtSpringProject";
        String DIALECT = "org.hibernate.dialect.MySQLDialect";
        String SHOW_SQL = "true";
        String HBM2DDL_AUTO = "update";

        when(hibernateConfiguration.PACKAGES_TO_SCAN).thenReturn(PACKAGES_TO_SCAN);
        when(hibernateConfiguration.DIALECT).thenReturn(DIALECT);
        when(hibernateConfiguration.SHOW_SQL).thenReturn(SHOW_SQL);
        when(hibernateConfiguration.HBM2DDL_AUTO).thenReturn(HBM2DDL_AUTO);

        LocalSessionFactoryBean sessionFactory = hibernateConfiguration.sessionFactory();

        assertEquals(PACKAGES_TO_SCAN, sessionFactory.getPackagesToScan());
        assertEquals(DIALECT, sessionFactory.getHibernateProperties().getProperty("hibernate.dialect"));
        assertEquals(SHOW_SQL, sessionFactory.getHibernateProperties().getProperty("hibernate.show_sql"));
        assertEquals(HBM2DDL_AUTO, sessionFactory.getHibernateProperties().getProperty("hibernate.hbm2ddl.auto"));
    }

    @Test
    public void testTransactionManager() {
        HibernateTransactionManager transactionManager = hibernateConfiguration.transactionManager();

        assertNotEquals(null, transactionManager.getSessionFactory());
    }
}