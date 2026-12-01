package org.idrisophie.command.services;

import org.idrisophie.command.entities.Product;
import org.idrisophie.command.repositories.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service 
public class ProductCommandService {
    
    @Autowired 
    private ProductRepository repository;

    public Product createProduct(Product product){
        return repository.save(product);
    }

    public Product updateProduct(Long id, Product product){
        Product existingProduct = repository.findById(id).get();
        existingProduct.setName(product.getName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setDescription(product.getDescription());
        return repository.save(existingProduct); 
    }
}
