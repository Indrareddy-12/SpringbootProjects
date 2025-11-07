package com.example.DbConectionProject.Configuration;

import jakarta.persistence.EntityManagerFactory;
import lombok.Data;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.HashMap;
import java.util.Map;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(
        basePackages = "com.example.DbConectionProject.Repository.DepartmentRepo",
        entityManagerFactoryRef = "mysqlEntityManager",
        transactionManagerRef = "mysqlTransactionManager"

)
public class MysqlConfiguration {

    @ConfigurationProperties(prefix = "spring.datasource.secondary")
    @Bean(name = "SecondaryDataSource")
    public DataSource SecondaryDataSource(){
        return DataSourceBuilder.create().build();
    }

    @Bean(name = "mysqlEntityManager")
    public LocalContainerEntityManagerFactoryBean mySqlEntityManager(@Qualifier("SecondaryDataSource")DataSource dataSource){

        LocalContainerEntityManagerFactoryBean emf=new LocalContainerEntityManagerFactoryBean();
        emf.setDataSource(dataSource);
        emf.setPackagesToScan("com.example.DbConectionProject.Entity.Department");
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        Map<String,Object> map=new HashMap<>();
        map.put("hibernate.dialect","org.hibernate.dialect.MySQLDialect");
        map.put("hibernate.hbm2ddl.auto","update");
        emf.setJpaPropertyMap(map);
        return emf;


    }

    @Bean(name = "mysqlTransactionManager")
    public PlatformTransactionManager mysqlTransactionManager(@Qualifier("mysqlEntityManager")EntityManagerFactory emf){

        return new JpaTransactionManager(emf);

    }


}
