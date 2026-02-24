package com.example.CURD.Service;

import com.example.webApp.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
// adding the list of item due to notusing the real Db we creates the dummt Db and adding the products using the constructors

    List<Product> product = new ArrayList<>(Arrays.asList(
            new Product(101,"lays",599),
            new Product(102,"chips",599),
            new Product(103,"bike",50000),
            new Product(104,"cam",9000)));

    public List<Product> getproduts()
    {
        return product;
    }

    // for getting the data
    public Product getproductByid(int productId)
    {
        return product.stream()
                .filter(p->p.getProductId()==productId)
                .findFirst().orElse(new Product(100,"no item found",0));
    }


    // for sending the data
    public void addproduct(Product prod){
        product.add(prod);    // here product is the list name and using the add method adding the prod inthe paranthasis
    }

    // to update the data

    public void updateproduct(Product prod)
    {
        int index=0;
        for(int i=0 ; i<product.size() ;i++){
            if(product.get(i).getProductId()==prod.getProductId())
            {
                index=i;
            }

        }
        product.set(index,prod);
    }


    //delete
    public void deleteproduct(int productId)
    {
        int index = 0;
        for (int i = 0; i < product.size(); i++)
        {
            if (product.get(i).getProductId() == productId)
            {
                index = i;
            }
        }

        product.remove(index);

    }
}
