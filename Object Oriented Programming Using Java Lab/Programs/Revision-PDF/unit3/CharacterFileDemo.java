package unit3;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
public class CharacterFileDemo {
    public static void main(String[] args) throws IOException {
        Path file = Files.createTempFile("java-lab-", ".txt");
        try (Writer w = Files.newBufferedWriter(file)) { w.write("Java"); }
        try (Reader r = Files.newBufferedReader(file)) {
            int ch; while ((ch = r.read()) != -1) System.out.print((char) ch);
        }
        System.out.println();
        Files.deleteIfExists(file);
    }
}
