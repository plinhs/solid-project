package solid;

import solid.discount.DiscountPolicy;
import solid.discount.PercentageDiscount;
import solid.order.Order;
import solid.order.OrderService;
import solid.order.Product;
import solid.printer.ConsolePrinter;
import solid.printer.InvoicePrinter;

public class Main {
    public static void main(String[] args) {

        DiscountPolicy discount = new PercentageDiscount(50);
        InvoicePrinter printer = new ConsolePrinter();

        OrderService service = new OrderService(discount, printer);

        Order order = new Order();
        order.addProduct(new Product("Book", 20));
        order.addProduct(new Product("Pen", 6));
        order.addProduct(new Product("Eraser", 5));


        service.checkout(order);
    }
}
