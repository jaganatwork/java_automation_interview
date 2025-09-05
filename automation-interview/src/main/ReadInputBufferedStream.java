import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ReadInputBufferedStream {
    public static void main(String[] args) throws IOException {
        // Enter data using BufferedReader
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.print("Enter your name: ");
        String name = bufferedReader.readLine();
        
        System.out.println("Hello, " + name + "!");
        
        bufferedReader.close();
    }
}