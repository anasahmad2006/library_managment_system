package lib;


import java.io.Serializable;

public class Book implements Serializable {

    private final int isbn;
    private String title;
    private String author;
    private String specialization;
    private int publicationYear;
    private int copies;
    private int borrowCount;


    public Book(int isbn, String title, String author, int publicationYear,
                String specialization, int copies) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.specialization = specialization;
        this.copies = copies;
        this.borrowCount = 0;

    }

    public int getIsbn() {
        return this.isbn;
    }
    public String getTitle() {
        return this.title;
    }
    public String getAuthor() {
        return this.author;
    }
    public int getPublicationYear() {
        return this.publicationYear;
    }
    public String getSpecialization() {
        return this.specialization;
    }
    public int getCopies() {
        return this.copies;
    }
    public int getBorrowCount() {
        return this.borrowCount;
    }


    public void increaseBorrowCount() {
        this.borrowCount++;
    }
    public void addCopies(int n) {
        this.copies += n;
    }
    public void borrowOneCopy() {
        this.copies--;
    }

}
