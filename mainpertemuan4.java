import java.io.FileWriter;

public class MainPertemuan4 {
    public static void main(String[] args) {
        try (FileWriter file = new FileWriter("output.txt")) {
            file.write("Hello Java!");
        } catch (Exception e) {
            System.out.println("Terjadi error");
        }
    }
}
