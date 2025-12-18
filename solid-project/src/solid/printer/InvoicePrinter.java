package solid.printer;

import solid.order.Order;


public interface InvoicePrinter {
    void print(Order order, double subtotal, double discount, double total);
}
