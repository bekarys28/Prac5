package Hometask5.Prototype;

public class Product implements Cloneable{
    String name;
    double price;

    Product(String n,double p){
        name=n;
        price=p;
    }

    public Product clone(){
        return new Product(name,price);
    }
}
