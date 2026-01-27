// java
import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec;
        ArrayList<Product> products = new ArrayList<>();

        final int FIELDS_LENGTH = 4;

        try {
            File workingDirectory = new File(System.getProperty("user.dir"));
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();

                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                int line = 0;
                while (reader.ready()) {
                    rec = reader.readLine();
                    line++;
                    System.out.printf("\nLine %4d %-60s ", line, rec);

                    String[] fields = rec.split(",");
                    if (fields.length == FIELDS_LENGTH) {
                        String id = fields[0].trim();
                        String name = fields[1].trim();
                        String desc = fields[2].trim();
                        double cost = Double.parseDouble(fields[3].trim());
                        Product p = new Product(id, name, desc, cost);
                        products.add(p);
                    } else {
                        System.out.println("\nFound a record that may be corrupt:");
                        System.out.println(rec);
                    }
                }
                reader.close();
                System.out.println("\n\nData file read!");

                // Print parsed products
                for (Product p : products) {
                    System.out.println(p);
                }
            } else {
                System.out.println("Failed to choose a file to process");
                System.out.println("Run the program again!");
                System.exit(0);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found!!!");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
