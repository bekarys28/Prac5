package Hometask5.Prototype;

public class MainOrder {
    public static void main(String[] args) {

        Order order1 = new Order();
        order1.products.add(
                new Product("Phone",800)
        );
        order1.delivery = 15;
        order1.payment = "Card";

        Order order2 = order1.clone();

        System.out.println(order2.payment);
    }
}