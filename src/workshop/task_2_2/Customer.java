package workshop.task_2_2;

import java.util.ArrayList;
import java.util.List;

public class Customer {

    private final String name;
    private final String city;
    private final List<Order> orders = new ArrayList<>();

    public Customer(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getCity() {
        return this.city;
    }

    public String getName() {
        return this.name;
    }

    public List<Order> getOrders() {
        return this.orders;
    }

    public void addOrder(Order anOrder) {
        this.orders.add(anOrder);
    }

    public double getTotalOrderValue() {
    // обчислення загальної вартості всіх замовлень клієнта через Stream API та mapToDouble
        return this.orders.stream()
                .mapToDouble(Order::getValue)
                .sum();
    }

    public double getMostExpensiveItemValue() {
    // знаходження найдорожчого товару серед всіх замовлень клієнта через Stream API та max
    // якщо замовлень немає, повертає 0.0
        return this.orders.stream()
                .mapToDouble(Order::getMostExpensiveItemValue)
                .max()
                .orElse(0.0);
    }
}