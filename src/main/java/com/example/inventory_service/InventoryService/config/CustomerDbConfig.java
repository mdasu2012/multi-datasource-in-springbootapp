package com.example.inventory_service.InventoryService.config;

import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(

        basePackages = "com.example.inventory_service.InventoryService.repository.customer",
        entityManagerFactoryRef = "customerEntityManagerFactory",
        transactionManagerRef = "customerTransactionManager"
)
public class CustomerDbConfig {

    @Primary
    @Bean
    @ConfigurationProperties(prefix = "app.datasource.customer")
    public DataSourceProperties customerDataSourceProperties(){
        return  new DataSourceProperties();
    }

    @Primary
    @Bean
    public DataSource customerDataSource(){
       return customerDataSourceProperties()
               .initializeDataSourceBuilder()
               .build();
    }

    @Primary
    @Bean(name = "customerEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean customerEntityManagerFactory(
            EntityManagerFactoryBuilder builder){
        return builder
                .dataSource(customerDataSource())
                .packages("com.example.inventory_service.InventoryService.entity.customer")
                .persistenceUnit("customer")
                .build();
    }


    @Primary
    @Bean(name = "customerTransactionManager")
    public PlatformTransactionManager customerTransactionManager(
            @Qualifier("customerEntityManagerFactory")EntityManagerFactory entityManagerFactory){
        return  new JpaTransactionManager((entityManagerFactory));
    }



}
