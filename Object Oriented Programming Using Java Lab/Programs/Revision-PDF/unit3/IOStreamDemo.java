package unit3;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
public class IOStreamDemo {
    public static void main(String[] args) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        output.write(65); // Raw byte 65 is the ASCII code for A.
        ByteArrayInputStream input =
                new ByteArrayInputStream(output.toByteArray());
        System.out.println((char) input.read());
    }
}
