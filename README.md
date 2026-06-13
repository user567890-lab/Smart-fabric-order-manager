# 🧵 Smart Fabric Order Manager

A console-based Java application that automates billing and invoice generation for a fabric business — handling both **domestic** and **international export** orders with real-world pricing logic.

---

## 📌 Overview

The fabric industry requires different pricing rules depending on the destination of goods:

- **Domestic orders** receive a **5% discount** to encourage local trade
- **Export orders** are charged a **10% customs duty** on top of the base amount

This project models that business logic using core **Object-Oriented Programming** principles in Java.

---

## ⚙️ Features

- Select order type: Domestic or Export
- Enter client name, rate per roll (PKR), and number of rolls
- Automatic calculation of:
  - Gross amount
  - Discount (domestic) or Custom Duty (export)
  - Final net payable amount
- Clean formatted invoice printed to console

---

## 🖥️ Sample Output

**Domestic Order:**
```
========================================
     SMART FABRIC ORDER MANAGER         
      [ DOMESTIC ORDER INVOICE ]        
========================================
Client Name  : Ali Traders
Base Rate    : PKR 500.0
Total Rolls  : 20
Gross Amount : PKR 10000.0
Discount 5%  : PKR 500.0
----------------------------------------
Net Payable  : PKR 9500.0
========================================
```

**Export Order:**
```
========================================
     SMART FABRIC ORDER MANAGER         
       [ EXPORT ORDER INVOICE ]         
========================================
Client Name  : Global Textiles Co.
Base Rate    : PKR 800.0
Total Rolls  : 15
Gross Amount : PKR 12000.0
Custom Duty  : PKR 1200.0
----------------------------------------
Net Payable  : PKR 13200.0
========================================
```

---

## 🏗️ OOP Concepts Applied

| Concept | Implementation |
|---|---|
| **Class & Object** | `Order`, `DomesticOrder`, `ExportOrder` classes |
| **Encapsulation** | Private fields with getters/setters in `Order` |
| **Inheritance** | `DomesticOrder` and `ExportOrder` extend `Order` |
| **Polymorphism** | `calculateBill()` and `displayInvoice()` overridden in subclasses |
| **Method Overriding** | Each subclass applies its own pricing logic |

---

## 🚀 How to Run

### Prerequisites
- Java JDK 8 or above installed
- Any Java IDE (IntelliJ, Eclipse, VS Code) or terminal

### Steps

```bash
# Clone the repository
git clone https://github.com/mrayanansari06/smart-fabric-order-manager.git

# Navigate to src folder
cd smart-fabric-order-manager/src

# Compile
javac Main.java

# Run
java Main
```

Or run directly on **[OneCompiler](https://onecompiler.com/java)** — paste `Main.java` and hit Run.

---

## 📁 Project Structure

```
smart-fabric-order-manager/
│
├── src/
│   └── Main.java        # All classes and entry point
│
└── README.md
```

---

## 👤 Author

**Muhammad Rayan Ansari**  
BS Software Engineering — NUML, Multan Campus  
[LinkedIn](https://linkedin.com/in/mrayanansari06) · [GitHub](https://github.com/mrayanansari06)

---

## 📚 Context

Built as part of the **Object-Oriented Programming (Java)** course at NUML.  
Demonstrates practical application of OOP principles to a real-world fabric industry billing scenario.
