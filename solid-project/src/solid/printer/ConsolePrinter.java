package solid.printer;

import solid.order.Order;
import solid.order.Product;

public class ConsolePrinter implements InvoicePrinter {

    public void print(Order order, double subtotal, double discount, double total) {
        System.out.println("----- INVOICE -----");
        for (Product p : order.getProducts()) {
            System.out.println(p.getName() + " : " + p.getPrice());
        }
        System.out.println("Subtotal: " + subtotal);
        System.out.println("Discount: " + discount);
        System.out.println("Total: " + total);
    }
}
