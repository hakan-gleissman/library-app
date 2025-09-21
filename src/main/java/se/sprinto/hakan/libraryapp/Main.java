package se.sprinto.hakan.libraryapp;

import se.sprinto.hakan.libraryapp.model.Author;
import se.sprinto.hakan.libraryapp.model.Book;
import se.sprinto.hakan.libraryapp.model.Borrower;
import se.sprinto.hakan.libraryapp.model.Loan;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static Borrower findBorrower(List<Borrower> borrowers, String username, String password) {
        for (Borrower b : borrowers) {
            if (b.getUsername().equals(username) && b.getPassword().equals(password)) {
                return b;
            }
        }
        return null;
    }

    private static Book findBookByIsbn(List<Book> books, String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    private static boolean isBookLoaned(List<Loan> loans, String isbn) {
        for (Loan loan : loans) {
            if (loan.getBook().getIsbn().equals(isbn)) return true;
        }
        return false;
    }

    private static void listBooks(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Inga böcker.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void listLoans(List<Loan> loans) {
        if (loans.isEmpty()) {
            System.out.println("Inga aktiva lån.");
            return;
        }
        for (Loan loan : loans) {
            System.out.println(loan);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Borrower> borrowers = new ArrayList<>();
        borrowers.add(new Borrower("håkan", "123", "Håkan Gleissman"));
        borrowers.add(new Borrower("kalle", "abc", "Kalle Karlsson"));

        List<Book> books = new ArrayList<>();
        books.add(new Book("Java Basics", "111", new Author("James Gosling")));
        books.add(new Book("Clean Code", "222", new Author("Robert C. Martin")));
        books.add(new Book("Effective Java", "333", new Author("Joshua Bloch")));

        List<Loan> loans = new ArrayList<>();

        while (true) {
            Borrower currentBorrower = null;
            boolean loggedIn = false;
            // Inloggning
            while (!loggedIn) {
                System.out.print("Ange username: ");
                String username = scanner.nextLine().trim();
                System.out.print("Ange password: ");
                String password = scanner.nextLine().trim();

                currentBorrower = findBorrower(borrowers, username, password);
                if (currentBorrower == null) {
                    System.out.println("Felaktiga inloggningsuppgifter, försök igen.");
                } else {
                    loggedIn = true;
                }
            }


            while (loggedIn) {
                System.out.println();
                System.out.println("1. Lista alla böcker");
                System.out.println("2. Låna en bok");
                System.out.println("3. Lista alla lån");
                System.out.println("4. Logga ut");
                System.out.print("Val: ");
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        listBooks(books);
                        break;

                    case "2":
                        System.out.print("Ange ISBN att låna: ");
                        String isbn = scanner.nextLine().trim();
                        Book bookToLoan = findBookByIsbn(books, isbn);
                        if (bookToLoan == null) {
                            System.out.println("Boken med ISBN " + isbn + " finns inte.");
                            break;
                        }
                        if (isBookLoaned(loans, isbn)) {
                            System.out.println("Boken är redan utlånad.");
                            break;
                        }
                        loans.add(new Loan(currentBorrower, bookToLoan));
                        System.out.println("Lån genomfört: " + bookToLoan.getTitle());
                        break;

                    case "3":
                        listLoans(loans);
                        break;

                    case "4":
                        loggedIn = false; // återgå till inloggning
                        break;

                    default:
                        System.out.println("Ogiltigt val.");
                }
            }
        }
    }
}

