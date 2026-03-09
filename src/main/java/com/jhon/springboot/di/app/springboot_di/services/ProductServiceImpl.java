package com.jhon.springboot.di.app.springboot_di.services;

import java.util.List;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.jhon.springboot.di.app.springboot_di.models.Product;
import com.jhon.springboot.di.app.springboot_di.repositories.ProductRepository;


@Service
public class ProductServiceImpl implements ProductService {

    @Value("${config.price}")
    private Double numero;

    private ProductRepository repository;
    
    public ProductServiceImpl( @Qualifier("productJson") ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll()
                .stream()
                .map(p -> {
                    Double priceImp = p.getPrice() * numero.doubleValue();
                    // Product newProd = new Product(null,null,null);

                    Product newPro = (Product) p.clone();
                    newPro.setPrice(priceImp.longValue());
                    return newPro;

                    //p.setPrice(priceImp.longValue());
                    //return p;
                })
                .collect(Collectors.toList());
    }

    @Override
    public Product findById(Long id) {
        return repository.findById(id);
    }

}




