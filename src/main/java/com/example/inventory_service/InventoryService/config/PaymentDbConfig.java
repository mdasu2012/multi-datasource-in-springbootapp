package com.example.inventory_service.InventoryService.config;


import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.example.inventory_service.InventoryService.repository.payment",
        entityManagerFactoryRef = "paymentEntityManagerFactory",
        transactionManagerRef = "paymentTransactionManager"
)
public class PaymentDbConfig {


    @Bean
    @ConfigurationProperties(prefix = "app.datasource.payment")
    public DataSourceProperties paymentDataSourceProperties(){
        return  new DataSourceProperties();
    }

    @Bean(name = "paymentDataSource")
    public DataSource paymentDataSource(){
        return  paymentDataSourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean(name = "paymentEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean paymentEntityManagerFactory(EntityManagerFactoryBuilder builder){
        return  builder
                .dataSource(paymentDataSource())
                .packages("com.example.inventory_service.InventoryService.entity.payment")
                .persistenceUnit("payment")
                .build();

    }

    @Bean(name = "paymentTransactionManager")
    public PlatformTransactionManager paymentPlatformTransactionManager(
            @Qualifier("paymentEntityManagerFactory") EntityManagerFactory entityManagerFactory
            ){
        return  new JpaTransactionManager(entityManagerFactory);

    }


}
