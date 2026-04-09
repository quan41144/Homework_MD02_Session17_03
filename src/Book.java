public class Book {
    private int id;
    private String title;
    private String author;
    private int published_year;
    private double price;
    public Book(String title, String author, int published_year, double price) {
        this.title = title;
        this.author = author;
        this.published_year = published_year;
        this.price = price;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublished_year() {
        return published_year;
    }

    public void setPublished_year(int published_year) {
        this.published_year = published_year;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    @Override
    public String toString() {
        return "Title: " +  title + ", Author: " + author + ", Published Year: " + published_year + ", Price: " + price;
    }
}
