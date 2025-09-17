package com.RIS.MVC.example.Service;

import com.RIS.MVC.example.Model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class ProductService {
   List<Product>products=new ArrayList<>(Arrays.asList(
           new Product(101,"Iphone",90000),
           new Product(102,"cannon camera",100000),
           new Product(103,"Drone",70000)));

   public List<Product>getProducts(){
       return products;
   }
   public Product getProductById(int prodId){
       return products.stream()
               .filter(p->p.getProdId()==prodId)
               .findFirst().orElse(new Product(100,"no Item",0));
   }
   public void addProduct(Product prod){
       products.add(prod);
   }

    public void updateProduct(Product prod) {
       int index=0;
       for(int i=0;i<products.size();i++)
           if(products.get(i).getProdId()==prod.getProdId())
               index=i;
       products.set(index,prod);
    }

    public void deleteProduct(int prodId) {
        int index=0;
        for(int i=0;i<products.size();i++)
            if(products.get(i).getProdId()==prodId)
                index=i;
       products.remove(index);
    }
}
