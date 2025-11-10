interface PaymentProcessor {
    void processPayment(double amount);
    default void refund(double amount) {
        System.out.println("Refund of " + amount + " processed (default).");
    }
}

class PayPal implements PaymentProcessor {
    public void processPayment(double amount) { System.out.println("Processed via PayPal: " + amount); }
}

interface Exportable {
    void exportToCSV();
    void exportToPDF();
    default void exportToJSON() { System.out.println("Exported to JSON (default)."); }
}

class Report implements Exportable {
    public void exportToCSV() { System.out.println("CSV export done."); }
    public void exportToPDF() { System.out.println("PDF export done."); }
}

interface VehicleDashboard {
    void displaySpeed();
    default void displayBattery() { System.out.println("Battery: 85%"); }
}

class ElectricCar implements VehicleDashboard {
    public void displaySpeed() { System.out.println("Speed: 60 km/h"); }
}

public class DefaultMethodsDemo {
    public static void main(String[] args) {
        PaymentProcessor pp = new PayPal();
        pp.processPayment(500);
        pp.refund(100);

        Report report = new Report();
        report.exportToJSON();

        ElectricCar ev = new ElectricCar();
        ev.displayBattery();
    }
}
