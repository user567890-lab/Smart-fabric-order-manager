import java.util.Scanner;

class Order {

    private String clientName;
    private double baseRate;
    private int rollCount;

    public Order(String clientName, double baseRate, int rollCount) {
        this.clientName = clientName;
        this.baseRate = baseRate;
        this.rollCount = rollCount;
    }

    public String getClientName() { return clientName; }
    public void setClientName(String name) { this.clientName = name; }

    public double getBaseRate() { return baseRate; }
    public void setBaseRate(double rate) { this.baseRate = rate; }

    public int getRollCount() { return rollCount; }
    public void setRollCount(int count) { this.rollCount = count; }

    public double calculateBill() {
        return baseRate * rollCount;
    }

    public void displayInvoice() {
        double total = calculateBill();
        System.out.println("========================================");
        System.out.println("     SMART FABRIC ORDER MANAGER         ");
        System.out.println("========================================");
        System.out.println("Client : " + clientName);
        System.out.println("Rate   : PKR " + baseRate);
        System.out.println("Rolls  : " + rollCount);
        System.out.println("----------------------------------------");
        System.out.println("Total  : PKR " + total);
        System.out.println("========================================");
    }
}

class DomesticOrder extends Order {

    public DomesticOrder(String clientName, double baseRate, int rollCount) {
        super(clientName, baseRate, rollCount);
    }

    @Override
    public double calculateBill() {
        double gross    = getBaseRate() * getRollCount();
        double discount = gross * 0.05;
        return gross - discount;
    }

    @Override
    public void displayInvoice() {
        double gross      = getBaseRate() * getRollCount();
        double discount   = gross * 0.05;
        double netPayable = gross - discount;

        System.out.println("========================================");
        System.out.println("     SMART FABRIC ORDER MANAGER         ");
        System.out.println("      [ DOMESTIC ORDER INVOICE ]        ");
        System.out.println("========================================");
        System.out.println("Client Name  : " + getClientName());
        System.out.println("Base Rate    : PKR " + getBaseRate());
        System.out.println("Total Rolls  : " + getRollCount());
        System.out.println("Gross Amount : PKR " + gross);
        System.out.println("Discount 5%  : PKR " + discount);
        System.out.println("----------------------------------------");
        System.out.println("Net Payable  : PKR " + netPayable);
        System.out.println("========================================");
    }
}

class ExportOrder extends Order {

    public ExportOrder(String clientName, double baseRate, int rollCount) {
        super(clientName, baseRate, rollCount);
    }

    @Override
    public double calculateBill() {
        double gross      = getBaseRate() * getRollCount();
        double customDuty = gross * 0.10;
        return gross + customDuty;
    }

    @Override
    public void displayInvoice() {
        double gross      = getBaseRate() * getRollCount();
        double customDuty = gross * 0.10;
        double netPayable = gross + customDuty;

        System.out.println("========================================");
        System.out.println("     SMART FABRIC ORDER MANAGER         ");
        System.out.println("       [ EXPORT ORDER INVOICE ]         ");
        System.out.println("========================================");
        System.out.println("Client Name  : " + getClientName());
        System.out.println("Base Rate    : PKR " + getBaseRate());
        System.out.println("Total Rolls  : " + getRollCount());
        System.out.println("Gross Amount : PKR " + gross);
        System.out.println("Custom Duty  : PKR " + customDuty);
        System.out.println("----------------------------------------");
        System.out.println("Net Payable  : PKR " + netPayable);
        System.out.println("========================================");
    }
}

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Smart Fabric Order Manager");

        System.out.print("Enter Client Name: ");
        String name = sc.nextLine();

        System.out.println("Select Order Type:");
        System.out.println("1 - Domestic Order");
        System.out.println("2 - Export Order");
        System.out.print("Enter Choice: ");
        int type = sc.nextInt();

        System.out.print("Enter Base Rate per Roll (PKR): ");
        double rate = sc.nextDouble();

        System.out.print("Enter Total Number of Rolls: ");
        int rolls = sc.nextInt();

        Order order;

        if (type == 1) {
            order = new DomesticOrder(name, rate, rolls);
        } else {
            order = new ExportOrder(name, rate, rolls);
        }

        order.displayInvoice();

        sc.close();
    }
}
