package se.sprinto.hakan.libraryapp.model;

import java.time.LocalDateTime;

public class Loan {
    private LocalDateTime loanDate;
    private Borrower borrower;
    private Book book;

    public Loan() {
    }

    public Loan(Borrower borrower, Book book) {
        this.loanDate = LocalDateTime.now();
        this.borrower = borrower;
        this.book = book;
    }

    public LocalDateTime getLoanDate() {
        return loanDate;
    }

    public Borrower getBorrower() {
        return borrower;
    }

    public Book getBook() {
        return book;
    }

    public void setLoanDate(LocalDateTime loanDate) {
        this.loanDate = loanDate;
    }

    public void setBorrower(Borrower borrower) {
        this.borrower = borrower;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    @Override
    public String toString() {
        return borrower.getName() + " lånade " + book.getTitle()
                + " (ISBN: " + book.getIsbn() + ") " + loanDate;
    }
}

