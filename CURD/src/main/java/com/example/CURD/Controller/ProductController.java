package com.example.CURD.Controller;

import com.example.webApp.Model.Product;
import com.example.CURD.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductService service;


    @GetMapping ("/product")
    public List<Product> getproducts()

    {
        return service.getproduts();
    }

    // getting the data
    @GetMapping("/product/{productId}")
    public Product getproductByid(@PathVariable  int productId)
    {
        return service.getproductByid(productId);

    }

    // sending the data
    @PostMapping ("/product")
    public void addproduct(@RequestBody Product prod)
    {
        service.addproduct(prod);

    }

    //put the data or update the data
    @PutMapping("product")
    public void update(@RequestBody Product prod)
    {
        service.updateproduct(prod);

    }

    // Delete the product
    @DeleteMapping("/product/{productId}")
    public void deleteproduct(@PathVariable int productId){
        service.deleteproduct(productId);

    }

}
