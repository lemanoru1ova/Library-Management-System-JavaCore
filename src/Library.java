import java.util.ArrayList;
class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Kitab ugurla elave edildi");
    }

    public boolean removeBookByNumber(String number) {
        for (Book book : books) {
            if (book.getNumber().equals(number)) {
                books.remove(book);
                System.out.println("Kitab silindi");
                return true;
            }
        }
        System.out.println("Bu nomre ile kitab tapilmadi");
        return false;
    }

    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("Kitabxanada hecbor kitab yoxdu");
        }
        else {
            System.out.println("\n=== Kitabxanadaki Kitablar ===");
            for (int i = 0; i < books.size(); i++) {
                System.out.println((i + 1) + ". " + books.get(i));
            }
        }
    }

    public Book findBookByNumber(String number) {
        for (Book book : books) {
            if (book.getNumber().equals(number)) {
                return book;
            }
        }
        return null;
    }
}
