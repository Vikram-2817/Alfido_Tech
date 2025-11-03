import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class file {
  public static void main(String[] args) {
      String filepath = "example.txt";
      try {
        BufferedReader reader = new BufferedReader(new FileReader(filepath));
        String line;
        System.out.println("Contents on the file:\n");

        while((line = reader.readLine()) != null){
          System.out.println(line);
        }
        reader.close();
      }catch (IOException e) {
        System.out.println("An error occurred while reading the file");
        e.printStackTrace();
      }
  }
}
