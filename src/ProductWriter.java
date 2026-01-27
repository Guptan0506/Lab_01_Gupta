import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

public class ProductWriter {
    public static void main(String[] args) {
        String ID;
        String name;
        String desc;
        double cost;
        boolean done = false;

        Scanner in = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();

        // Collect Product objects from user input
        do {
            ID = SafeInput.getNonZeroLenString(in, "Enter the ID");
            name = SafeInput.getNonZeroLenString(in, "Enter the name");
            desc = SafeInput.getNonZeroLenString(in, "Enter the description");
            cost = SafeInput.getDouble(in, "Enter the cost");

            Product p = new Product(ID, name, desc, cost);
            products.add(p);

            done = SafeInput.getYNConfirm(in, "Are you done");
        } while (!done);

        // Prepare output file path: within project src folder
        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "\\src\\ProductTestData.txt");

        // Write products to file as CSV
        try {
            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

            for (Product p : products) {
                String csvRec = p.getId() + ", " + p.getName() + ", " + p.getDescription() + ", " + p.getCost();
                writer.write(csvRec, 0, csvRec.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("Data file written!");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Print saved products for inspection
        System.out.println("\nSaved products:");
        for (Product p : products) {
            System.out.println(p);
        }
    }
}
