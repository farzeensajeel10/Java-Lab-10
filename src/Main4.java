import java.io.*;
import java.nio.charset.StandardCharsets;

public class Main4 {

    public static void main(String[] args) {

        String inputFile = "studentsEN.txt";
        String outputFile = "grade5students.txt";

        try (
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new FileInputStream(inputFile), StandardCharsets.UTF_16)
                );
                BufferedWriter writer = new BufferedWriter(
                        new OutputStreamWriter(new FileOutputStream(outputFile), StandardCharsets.UTF_8)
                )
        ) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().endsWith("5")) {
                    writer.write(line);
                    writer.newLine();
                }
            }

            System.out.println("Done! Students with grade 5 saved to: " + outputFile);

        } catch (FileNotFoundException e) {
            System.out.println("Input file not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO error: " + e.getMessage());
        }
    }
}