package solid.order;

import solid.discount.DiscountPolicy;
import solid.printer.InvoicePrinter;


public class OrderService {

    private DiscountPolicy discountPolicy;
    private InvoicePrinter printer;

    public OrderService(DiscountPolicy discountPolicy, InvoicePrinter printer) {
        this.discountPolicy = discountPolicy;
        this.printer = printer;
    }

    public void checkout(Order order) {
        double subtotal = order.totalPrice();
        double discount = discountPolicy.applyDiscount(subtotal);
        double total = subtotal - discount;

        printer.print(order, subtotal, discount, total);
    }
}
