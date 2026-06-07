import java.util.ArrayList;

class User {
    String username;
    String password;
    ArrayList<Book> borrowedBooks;

    User(String username, String password) {
        this.username = username;
        this.password = password;
        this.borrowedBooks = new ArrayList<>();
    }
}