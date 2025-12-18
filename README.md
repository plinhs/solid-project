# SOLID Invoice Project

## Project Focus

The **main topic of this project is SOLID**.  
The entire codebase is designed to demonstrate the **SOLID principles** clearly and intentionally through a simple invoice system.

The project also contains:
- A Java **REST API**
- A basic **frontend (HTML / CSS / JavaScript)**

These exist only to show that the **SOLID-based core logic** works independently from the delivery layer.

---

## Why This Project Is SOLID

The project follows SOLID principles by:
- Separating responsibilities into focused classes
- Using interfaces for behavior that can vary
- Injecting dependencies instead of hard-coding implementations

All business logic is isolated from the API and UI layers.

---

## SOLID Principles in the Code

| Class | Responsibility | SOLID Principle(s) |
|------|---------------|-------------------|
| `DiscountPolicy` | Discount abstraction | DIP, OCP |
| `PercentageDiscount` | Percentage discount calculation | SRP, LSP |
| `Product` | Product data (name, price) | SRP |
| `Order` | Manages products and calculates subtotal | SRP |
| `OrderService` | Checkout logic using abstractions | DIP, SRP |
| `InvoicePrinter` | Invoice output abstraction | ISP, DIP, OCP |
| `ConsolePrinter` | Prints invoice to console | SRP, LSP |
| `StringInvoicePrinter` | Generates invoice text (API usage) | SRP, LSP |
| `ApiServer` / `SimpleApiServer` | REST API layer | SRP |
| `Main` | Console-based demonstration | Composition only |

---

## REST API and Frontend

- The **REST API** exposes `/api/invoice` and creates invoices using SOLID-based services.
- The **frontend** sends product and discount data to the API and displays the returned invoice.
- No business logic exists in the API or frontend layers.

---

## Project Flow

Frontend  
→ REST API  
→ `OrderService`  
→ `DiscountPolicy`  
→ `InvoicePrinter`  
→ Response to frontend

---

## Conclusion

This project is intentionally simple and **SOLID-focused**.  
It demonstrates how applying SOLID principles results in clean, extensible, and maintainable Java code, even when used with a REST API and frontend.
