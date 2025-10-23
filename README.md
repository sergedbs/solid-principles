# SOLID Principles Demo: Simple Checkout System

A simple Java application demonstrating the SOLID principles through a basic order checkout system.

## What Does This Application Do?

This is a minimal e-commerce checkout system that:

1. Creates an order with multiple items
2. Calculates the final price by applying discounts and taxes
3. Processes payment for the order
4. Saves the order to a repository
5. Retrieves and displays the saved order

### Example Flow

```txt
Base Price: $1000.00
- Apply 15% discount: -$150.00 = $850.00
- Apply 10% tax on discounted price: +$85.00
- Final Total: $935.00
```

## Architecture Overview

The application is organized into clean, focused packages:

```txt
org.sergedb.solid/
├── model/          # Domain objects (Order)
├── pricing/        # Price calculation logic
├── payment/        # Payment processing
├── repository/     # Data persistence
└── Main.java       # Application entry point
```

## How It Works

### 1. **Order Creation** (`model/Order.java`)

- Simple data class that holds order information
- Stores: order ID, list of items, and total price
- No business logic, just data storage

### 2. **Price Calculation** (`pricing/`)

The pricing system uses a composable design:

- **`TaxCalculator`** (interface): Defines how to calculate tax
  - **`FixedRateTax`**: Implements a fixed percentage tax (e.g., 10%)

- **`DiscountStrategy`** (interface): Defines how to apply discounts
  - **`PercentageDiscount`**: Implements percentage-based discounts (e.g., 15% off)

- **`PriceCalculator`**: Orchestrates the calculation

  ```java
  finalPrice = (basePrice - discount) + tax
  ```

### 3. **Payment Processing** (`payment/`)

- **`PaymentProcessor`** (interface): Defines payment contract
  - **`ConsolePaymentProcessor`**: Simple implementation that prints to console

### 4. **Order Storage** (`repository/`)

- **`OrderRepository`** (interface): Defines storage operations
  - **`InMemoryOrderRepository`**: Stores orders in a HashMap (in-memory)

### 5. **Main Application**

Wires everything together using **dependency injection**:

```java
// Create implementations
TaxCalculator tax = new FixedRateTax(0.10);
DiscountStrategy discount = new PercentageDiscount(0.15);
PriceCalculator calculator = new PriceCalculator(tax, discount);
PaymentProcessor payment = new ConsolePaymentProcessor();
OrderRepository repository = new InMemoryOrderRepository();

// Use them to process an order
Order order = new Order("ORD-001");
double total = calculator.calculateTotal(1000.0);
payment.processPayment(order);
repository.save(order);
```

## SOLID Principles Demonstrated

### **S - Single Responsibility Principle (SRP)**
>
> Each class has one reason to change.

**Examples:**

- **`Order`**: Only manages order data
- **`PriceCalculator`**: Only calculates prices
- **`PaymentProcessor`**: Only processes payments
- **`OrderRepository`**: Only handles storage
- **`FixedRateTax`**: Only calculates tax using a fixed rate

**Why it matters:** If tax calculation logic changes, only `FixedRateTax` needs to be modified. If storage changes, only `OrderRepository` needs to be modified. Changes are isolated.

### **O - Open/Closed Principle (OCP)**
>
> Open for extension, closed for modification.

**Examples:**

- Want a new discount type? Create `FixedAmountDiscount implements DiscountStrategy`, no changes to existing code
- Need a different tax calculation? Create `ProgressiveTax implements TaxCalculator`
- Want to save to a database? Create `DatabaseOrderRepository implements OrderRepository`
- Need a new payment method? Create `CreditCardProcessor implements PaymentProcessor`

**Why it matters:** New behaviors can be added without touching working code, reducing the risk of breaking existing functionality.

### **L - Liskov Substitution Principle (LSP)**
>
> Subtypes must be substitutable for their base types.

**Examples:**

- Any `PaymentProcessor` implementation can replace `ConsolePaymentProcessor`:

  ```java
  PaymentProcessor processor = new MockPaymentProcessor(); // Works!
  PaymentProcessor processor = new CreditCardProcessor(); // Works!
  PaymentProcessor processor = new PayPalProcessor();     // Works!
  ```

- Any `DiscountStrategy` can be swapped:

  ```java
  DiscountStrategy discount = new PercentageDiscount(0.15);
  // OR
  DiscountStrategy discount = new FixedAmountDiscount(50.0);
  // PriceCalculator works with either!
  ```

**Why it matters:** The calling code (`Main`, `PriceCalculator`) doesn't need to know which specific implementation it's using. All implementations honor the contract.

### **I - Interface Segregation Principle (ISP)**
>
> Clients shouldn't depend on interfaces they don't use.

**Examples:**

- **Small, focused interfaces:**
  - `TaxCalculator` has one method: `calculateTax()`
  - `DiscountStrategy` has one method: `applyDiscount()`
  - `PaymentProcessor` has one method: `processPayment()`
  - `OrderRepository` has only what's needed: `save()` and `findById()`

- **No fat interfaces:** Instead of creating one giant `OrderService` interface with 20 methods, responsibilities are split into focused interfaces.

**Why it matters:** Classes only implement methods they actually need. No forced empty implementations or unnecessary dependencies.

### **D - Dependency Inversion Principle (DIP)**
>
> Depend on abstractions, not concretions.

**Examples:**

- **`Main`** depends on interfaces, not concrete classes:

  ```java
  // Good: Depends on abstraction
  PaymentProcessor processor = new ConsolePaymentProcessor();
  
  // Bad (if we didn't use DIP):
  ConsolePaymentProcessor processor = new ConsolePaymentProcessor();
  ```

- **`PriceCalculator`** receives interfaces via constructor:

  ```java
  public PriceCalculator(TaxCalculator tax, DiscountStrategy discount) {
      this.taxCalculator = tax;        // Interface
      this.discountStrategy = discount; // Interface
  }
  ```

**Why it matters:** High-level code (business logic) doesn't depend on low-level details (implementations). Implementations can be swapped without changing high-level code. Perfect for testing (use mocks) and flexibility.

## Usage

**Expected Output:**

```txt
=== SOLID Principles Demo: Simple Checkout ===

Base price: $1000.0
Final total after discount and tax: $935.00

Processing payment for ORD-001 - Amount: $935.00
Payment successful!

Order saved: Order{id='ORD-001', items=[Laptop, Mouse, Keyboard], total=$935.00}

Retrieved: Order{id='ORD-001', items=[Laptop, Mouse, Keyboard], total=$935.00}
```
