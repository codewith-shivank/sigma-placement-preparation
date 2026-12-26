package unit3;
import unit3.packageexample.Message; // Use the public class from another namespace.
public class PackageDemo {
    public static void main(String[] args) {
        Message message = new Message();
        System.out.println(message.getText());
    }
}
