public class Book {

    // FIELDS:
    private String title;
    private String author;
    private int pages;
    private double price;

    // CONSTRUCTORS:
    public Book() {
        this("Unknown Title","Unknown Author",0,0.0);
    }

    public Book(String title, String author, int pages, double price) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.price = price;
    }

    public Book(Book other) {
        this(other.title, other.author, other.pages, other.price);
    }

    // GETTER METHODS
    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public double getPrice() {
        return price;
    }

    // SETTER METHODS WITH VALIDATION
    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        } else {
            this.title = "Unknown Title";
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.isEmpty()) {
            this.author = author;
        } else {
            this.author = "Unknown Author";
        }
    }

    public void setPages(int pages) {
        if (pages >= 0) {
            this.pages = pages;
        } else {
            this.pages = 0;
        }
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            this.price = 0.0;
        }
    }

    // UTILITY METHODS
    public double calculateReadingTime() {
        return ((pages * 250) / 200);
    }

    public boolean isExpensive() {
        return price > 25.00;
    }

    public boolean isLongBook() {
        return pages > 300;
    }

    public double getPricePerPage() {
        if  (pages > 0) {
            return (price / pages);
        } else {
            return 0.0;
        }
    }

    public void applyDiscount(double discountPercent) {
        if (100 >= discountPercent && discountPercent >= 0) {
            price = (price * (1 - discountPercent/100));
        }
    }

    // OVERRIDE METHODS
    @Override
    public String toString() {
        return "Book: \"" + title + "\" by " + author + " (" + pages + " pages, $" + price + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
            } else if (this == obj) {
            return true;
        } else if (obj.getClass() != this.getClass()) {
            return false;
        } else if (!title.equals(((Book) obj).title)) {
            return false;
        } else if (!author.equals(((Book) obj).author)) {
            return false;
        } else if (pages != ((Book) obj).pages) {
            return false;
        } else return price == ((Book) obj).price;
    }
}