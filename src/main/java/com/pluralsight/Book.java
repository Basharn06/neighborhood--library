package com.pluralsight;

public class Book {
    private int Id;
    private String isbn;
    private String Title;
    private Boolean isCheckedOut;
    private String CheckedOutTo;

    // Constructor
    public Book(int Id , String isbn , String Title , Boolean isCheckedOut , String CheckedOutTo ) {
        this.Id = Id;
        this.isbn = isbn;
        this.Title = Title;
        this.isCheckedOut = isCheckedOut;
        this.CheckedOutTo = CheckedOutTo;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitle() {
        return Title;
    }

    public void setTitle(String title) {
        Title = title;
    }

    public Boolean getCheckedOut() {
        return isCheckedOut;
    }

    public void setCheckedOut(Boolean checkedOut) {
        isCheckedOut = checkedOut;
    }

    public String getCheckedOutTo() {
        return CheckedOutTo;
    }

    public void setCheckedOutTo(String checkedOutTo) {
        CheckedOutTo = checkedOutTo;
    }

    @Override
    public String toString() {
        return "ID: " + Id + " | ISBN: " + isbn + " | Title: " + Title +
                " | Checked Out: " + isCheckedOut +
                (CheckedOutTo != null ? " | Checked Out To: " + CheckedOutTo : "");
    }
}
