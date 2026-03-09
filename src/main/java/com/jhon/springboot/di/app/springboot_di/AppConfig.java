package com.jhon.springboot.di.app.springboot_di;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.jhon.springboot.di.app.springboot_di.repositories.ProductRepository;
import com.jhon.springboot.di.app.springboot_di.repositories.ProductRepositoryJson;

@Configuration
@PropertySource(value = "classpath:config.properties",encoding = "UTF-8")
public class AppConfig {

    @Bean("productJson")
    //@Primary
    public ProductRepository productRepositoryJson(){
        return new ProductRepositoryJson();
    }

}
