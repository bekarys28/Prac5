package Hometask5.Prototype;

import java.util.ArrayList;
import java.util.List;

public class Order implements Cloneable{
    List<Product> products=new ArrayList<>();
    double delivery;
    String payment;

    public Order clone(){
        Order o=new Order();
        o.delivery=delivery;
        o.payment=payment;
        for(Product p:products)
            o.products.add(p.clone());
        return o;
    }
}