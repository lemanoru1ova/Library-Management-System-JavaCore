class Book {
    String title;
    String author;
    String number;
    boolean isBorrowed;

    Book(String title, String author, String number) {
        this.title = title;
        this.author = author;
        this.number = number;
        this.isBorrowed = false;
    }

    String getNumber() { return number; }

    public String toString() {
        return title + " - " + author + " (Nomre: " + number + ")" + (isBorrowed ? " [Goturulenler]" : " [Movcud]");
    }
}