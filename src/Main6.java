import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Main6 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first 3 digits of your bank account: ");
        String prefix = scanner.nextLine().trim();

        try {
            URL url = new URL("https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt");
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(url.openStream(), "ISO-8859-2")
            );

            String line;
            boolean found = false;

            while ((line = reader.readLine()) != null) {
                if (line.length() > 3 && line.substring(0, 3).equals(prefix)) {

                    String[] parts = line.trim().split("\\s{2,}");

                    // Only print what we need
                    System.out.println("Bank number: " + parts[0]);
                    System.out.println("Bank name:   " + parts[1]);

                    found = true;
                    break;
                }
            }

            reader.close();

            if (!found) {
                System.out.println("No bank found for prefix: " + prefix);
            }

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}