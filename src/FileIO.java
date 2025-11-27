import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileIO {

    // metode til at indlæse data (film og brugere) fra en fil med en liste af strenge som returtype
    // path bruges i Main
    public ArrayList<String> readMenu(String path) {
        ArrayList<String> menuData = new ArrayList<>(); // instantiering
        try (Scanner scan = new Scanner(new File(path))) {
            while (scan.hasNextLine()) menuData.add(scan.nextLine().trim());
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + path);
        }
        return menuData;
    }

    // læser watchlist
    public ArrayList<String> readOrders(String path) {
        ArrayList<String> readOrders = new ArrayList<>();
        File f = new File("data/orders.csv");
        try (Scanner scan = new Scanner(f)) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine().trim();
                if (!line.isEmpty()) readOrders.add(line);
            }
        } catch (FileNotFoundException ignored) {} // no file yet = empty list
        return readOrders;
    }


} // ends class