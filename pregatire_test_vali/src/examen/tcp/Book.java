package examen.tcp;

import java.io.Serializable;

public class Book implements Serializable {
    private int id;
    private String title;
    private String author;
    private double price;
    private boolean isAvailable;
    private Genre genre;

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public Genre getGenre() {
        return genre;
    }

    public Book(int id, String title, String author, double price, boolean isAvailable, Genre genre) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
        this.isAvailable = isAvailable;
        this.genre = genre;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", price=" + price +
                ", isAvailable=" + isAvailable +
                ", genre=" + genre +
                '}';
    }
}
