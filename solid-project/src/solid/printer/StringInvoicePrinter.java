package solid.printer;

import solid.order.Order;
import solid.order.Product;

public class StringInvoicePrinter implements InvoicePrinter {

    private String text = "";

    @Override
    public void print(Order order, double subtotal, double discount, double total) {
        StringBuilder sb = new StringBuilder();
        sb.append("----- INVOICE -----\n");
        for (Product p : order.getProducts()) {
            sb.append(p.getName()).append(" : ").append(p.getPrice()).append("\n");
        }
        sb.append("Subtotal: ").append(subtotal).append("\n");
        sb.append("Discount: ").append(discount).append("\n");
        sb.append("Total: ").append(total).append("\n");
        text = sb.toString();
    }

    public String getText() {
        return text;
    }
}
