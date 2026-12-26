import packageexample.Message; // Use the public class from another namespace.
public class PackageDemo {
    public static void main(String[] args) {
        Message message = new Message();
        System.out.println(message.getText());
    }
}
