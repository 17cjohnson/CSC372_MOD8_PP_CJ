package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Inventory library = new Inventory();
        int choice = 0;

        while (choice != 6) {
            System.out.println("\n-----Library Menu------");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search by Title");
            System.out.println("5. Print All Books");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = input.nextInt();
                input.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid. Try again.");
                input.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter Book ID: ");
                        int id = input.nextInt();
                        input.nextLine();

                        System.out.print("Enter Book Title: ");
                        String title = input.nextLine();

                        System.out.print("Enter Author's Name: ");
                        String author = input.nextLine();

                        System.out.print("Enter ISBN Number: ");
                        String isbn = input.nextLine();

                        System.out.print("Enter the Number of Pages: ");
                        int pages = input.nextInt();
                        input.nextLine();

                        Book newBook = new Book(id, title, author, isbn, pages);
                        library.addBook(newBook);
                    } catch (Exception e) {
                        System.out.println("Invalid. Try again.");
                        input.nextLine();
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Enter the ID of book being borrowed: ");
                        int borrowId = input.nextInt();
                        input.nextLine();

                        library.borrowBook(borrowId);
                    } catch (Exception e) {
                        System.out.println("Invalid. Try again.");
                        input.nextLine();
                    }
                    break;

                case 3:
                    try {
                        System.out.print("Enter the ID of the book being returned: ");
                        int returnId = input.nextInt();
                        input.nextLine();

                        library.returnBook(returnId);
                    } catch (Exception e) {
                        System.out.println("Invalid. Try again.");
                        input.nextLine();
                    }
                    break;

                case 4:
                    System.out.print("Enter full or partial book title: ");
                    String searchTitle = input.nextLine();
                    library.searchByTitle(searchTitle);
                    break;

                case 5:
                    library.printAll();
                    break;

                case 6:
                    System.out.println("Program Exited. Thank you, Goodbye!");
                    break;

                default:
                    System.out.println("Invalid. Please try again.");
            }
        }

        input.close();
    }
}