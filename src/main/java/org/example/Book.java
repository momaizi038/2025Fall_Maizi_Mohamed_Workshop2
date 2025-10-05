package org.example;

public class Book {
    private int id;
    private String title;
    private String isbn;
    private boolean isCheckOut;
    private String checkOutTo;

    public Book(String checkOutTo, boolean isCheckOut, String isbn, String title, int id) {
        this.checkOutTo = checkOutTo;
        this.isCheckOut = isCheckOut;
        this.isbn = isbn;
        this.title = title;
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCheckOutTo() {
        return checkOutTo;
    }

    public void setCheckOutTo(String checkOutTo) {
        this.checkOutTo = checkOutTo;
    }

    public boolean isCheckOut() {
        return isCheckOut;
    }

    public void setCheckOut(boolean checkOut) {
        isCheckOut = checkOut;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
    public void checkOut(String name) { isCheckOut = true; checkOutTo = name; }
    public void checkIn() { isCheckOut = false; checkOutTo = ""; }



    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", isbn='" + isbn + '\'' +
                ", isCheckOut=" + isCheckOut +
                ", checkOutTo='" + checkOutTo + '\'' +
                '}';
    }
}
