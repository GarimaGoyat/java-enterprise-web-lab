import java.util.ArrayList;
import java.util.List;

// Base Exception
class ApplicationException extends Exception {

    public ApplicationException(String message) {
        super(message);
    }
}

// Product Exceptions
class ProductException extends ApplicationException {

    public ProductException(String message) {
        super(message);
    }
}

class ProductNotFoundException extends ProductException {

    public ProductNotFoundException(String message) {
        super(message);
    }
}

class OutOfStockException extends ProductException {

    public OutOfStockException(String message) {
        super(message);
    }
}

// Payment Exceptions
class PaymentException extends ApplicationException {

    public PaymentException(String message) {
        super(message);
    }
}

class InvalidPaymentException extends PaymentException {

    public InvalidPaymentException(String message) {
        super(message);
    }
}

class InsufficientFundsException extends PaymentException {

    public InsufficientFundsException(String message) {
        super(message);
    }
}

// Order Exceptions
class OrderException extends ApplicationException {

    public OrderException(String message) {
        super(message);
    }
}

class EmptyCartException extends OrderException {

    public EmptyCartException(String message) {
        super(message);
    }
}


// Product class
class Product {

    int id;
    String name;
    double price;
    int stock;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
}


// Shopping Cart
class ShoppingCart {

    private List<Product> cart = new ArrayList<>();

    public void addProduct(Product product)
            throws ProductNotFoundException,
                   OutOfStockException {

        if (product == null) {
            throw new ProductNotFoundException(
                    "Product not found.");
        }

        if (product.stock <= 0) {
            throw new OutOfStockException(
                    product.name + " is out of stock.");
        }

        cart.add(product);
        System.out.println(product.name + " added to cart.");
    }

    public void removeProduct(int productId)
            throws ProductNotFoundException {

        for (Product p : cart) {

            if (p.id == productId) {
                cart.remove(p);
                System.out.println(
                        p.name + " removed from cart.");
                return;
            }
        }

        throw new ProductNotFoundException(
                "Product not found in cart.");
    }

    public double getTotal() {
        double total = 0;

        for (Product p : cart) {
            total += p.price;
        }

        return total;
    }

    public void searchProduct(int productId)
            throws ProductNotFoundException {

        for (Product p : cart) {

            if (p.id == productId) {
                System.out.println(
                        "Product found: " + p.name);
                return;
            }
        }

        throw new ProductNotFoundException(
                "Product not found.");
    }

    public void checkout(double payment)
            throws EmptyCartException,
                   InvalidPaymentException,
                   InsufficientFundsException {

        if (cart.isEmpty()) {
            throw new EmptyCartException(
                    "Cannot checkout: cart is empty.");
        }

        if (payment <= 0) {
            throw new InvalidPaymentException(
                    "Payment must be greater than zero.");
        }

        double total = getTotal();

        if (payment < total) {
            throw new InsufficientFundsException(
                    "Insufficient payment. Required: "
                            + total);
        }

        System.out.println(
                "Payment successful: " + payment);

        System.out.println(
                "Order placed successfully!");

        cart.clear();
    }
}


// Main
public class q7 {

    public static void main(String[] args) {

        ShoppingCart cart = new ShoppingCart();

        Product p1 =
                new Product(1, "Laptop", 50000, 5);

        Product p2 =
                new Product(2, "Mouse", 1000, 0);

        try {

            // Add product
            cart.addProduct(p1);

            // This generates OutOfStockException
            cart.addProduct(p2);

        } catch (ProductNotFoundException e) {

            System.out.println(
                    "Product Error: " + e.getMessage());

        } catch (OutOfStockException e) {

            System.out.println(
                    "Stock Error: " + e.getMessage());
        }


        try {

            // Search
            cart.searchProduct(1);

            // Remove
            // cart.removeProduct(1);

            // Checkout
            cart.checkout(40000);

        } catch (ProductException e) {

            System.out.println(
                    "Product Error: " + e.getMessage());

        } catch (PaymentException e) {

            System.out.println(
                    "Payment Error: " + e.getMessage());

        } catch (OrderException e) {

            System.out.println(
                    "Order Error: " + e.getMessage());

        }
    }
}