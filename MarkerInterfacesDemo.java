interface BackupSerializable {}
interface SensitiveData {}

class UserData implements BackupSerializable {
    String name = "John";
}

class PaymentInfo implements SensitiveData {
    String cardNumber = "1234-XXXX-XXXX-5678";
}

public class MarkerInterfacesDemo {
    public static void main(String[] args) {
        UserData user = new UserData();
        if (user instanceof BackupSerializable)
            System.out.println("User data is serializable for backup.");

        PaymentInfo info = new PaymentInfo();
        if (info instanceof SensitiveData)
            System.out.println("Payment info marked as sensitive.");
    }
}
