package hw;

import java.util.ArrayList;
import java.util.List;

class Product implements Cloneable {
    String name;
    double price;
    int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public Product clone() {
        return new Product(name, price, quantity);
    }
}

class Discount implements Cloneable {
    String name;
    double percent;

    public Discount(String name, double percent) {
        this.name = name;
        this.percent = percent;
    }

    public Discount clone() {
        return new Discount(name, percent);
    }
}

class Order implements Cloneable {
    List<Product> products = new ArrayList<>();
    List<Discount> discounts = new ArrayList<>();
    double deliveryCost;
    String paymentMethod;

    public void addProduct(Product p) {
        products.add(p);
    }

    public void addDiscount(Discount d) {
        discounts.add(d);
    }

    public Order clone() {
        Order copy = new Order();
        copy.deliveryCost = deliveryCost;
        copy.paymentMethod = paymentMethod;

        for (Product p : products)
            copy.products.add(p.clone());

        for (Discount d : discounts)
            copy.discounts.add(d.clone());

        return copy;
    }

    public void show() {
        System.out.println("Метод оплаты: " + paymentMethod);
        System.out.println("Доставка: " + deliveryCost);

        for (Product p : products)
            System.out.println(p.name + " x" + p.quantity + " = " + p.price);

        for (Discount d : discounts)
            System.out.println("Скидка: " + d.name + " " + d.percent + "%");

    }
}

public class prototype {
    public static void main(String[] args) {

        Order original = new Order();
        original.paymentMethod = "Карта";
        original.deliveryCost = 300;

        original.addProduct(new Product("Елка", 250000, 1));
        original.addDiscount(new Discount("Новогодняя", 10));

        Order clone = original.clone();
        clone.paymentMethod = "Наличные";

        original.show();
        clone.show();
    }
}
