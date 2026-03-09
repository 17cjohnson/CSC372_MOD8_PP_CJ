package library;
import java.util.ArrayList;

public class Inventory {
    private ArrayList<Book> inventoryList;
    private ArrayList<Book> lendingList;

    public Inventory() {
        inventoryList = new ArrayList<Book>();
        lendingList = new ArrayList<Book>();
    }

    public void addBook(Book book) {
        inventoryList.add(book);
        System.out.println("Book added to the library.");
    }

    public void borrowBook(int id) {
        for (int i = 0; i < inventoryList.size(); i++) {
            if (inventoryList.get(i).getId() == id) {
                Book borrowedBook = inventoryList.get(i);
                inventoryList.remove(i);
                lendingList.add(borrowedBook);
                System.out.println("Book successfully borrowed.");
                return;
            }
        }

        System.out.println("Book not found or already borrowed.");
    }

    public void returnBook(int id) {
        for (int i = 0; i < lendingList.size(); i++) {
            if (lendingList.get(i).getId() == id) {
                Book returnedBook = lendingList.get(i);
                lendingList.remove(i);
                inventoryList.add(returnedBook);
                System.out.println("Book successfully returned.");
                return;
            }
        }

        System.out.println("Error, book not found.");
    }

    public void printAll() {
        if (inventoryList.size() == 0) {
            System.out.println("No books in inventory.");
        } else {
            for (int i = 0; i < inventoryList.size(); i++) {
                inventoryList.get(i).printBookInfo();
            }
        }
    }

    public void searchByTitle(String title) {
        boolean found = false;

        for (int i = 0; i < inventoryList.size(); i++) {
            if (inventoryList.get(i).getTitle().toLowerCase().contains(title.toLowerCase())) {
                inventoryList.get(i).printBookInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching book found.");
        }
    }

    public int getInventoryCount() {
        return inventoryList.size();
    }

    public int getLendingCount() {
        return lendingList.size();
    }
}