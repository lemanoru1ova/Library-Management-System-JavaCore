import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);

    private static ArrayList<User> users = new ArrayList<>();
    private static ArrayList<Book> books = new ArrayList<>();
    private static User loggedUser = null;

    public static void main(String[] args) {
        books.add(new Book("1984", "George Orwell", "161518"));
        books.add(new Book("Sefiller", "Victor Hugo", "272422"));
        books.add(new Book("Yuzyillik yalnizlik","Gabriel Garcia", "233412"));

        while (true) {
            if (loggedUser == null) {
                System.out.println("\n=== KİTABXANA ===");
                System.out.println("1. Hesab yoxdursa, qeydiyyat");
                System.out.println("2. Hesab varsa, daxil ol");
                System.out.println("3. Kitabları goster");
                System.out.println("4. Exit");
                System.out.print("Secim: ");
                int choice = sc.nextInt(); sc.nextLine();

                if (choice == 1) {
                    System.out.print("İstifadeci adı: ");
                    String user = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    boolean exists = false;
                    for (User u : users) {
                        if (u.username.equals(user)) {
                            exists = true;
                            break;
                        }
                    }
                    if (exists) {
                        System.out.println("Bu istifadeci artiq var");
                    } else {
                        users.add(new User(user, pass));
                        System.out.println("Qeydiyyat oldu!");
                    }
                }
                else if (choice == 2) {
                    System.out.print("İstifadəçi adı: ");
                    String user = sc.nextLine();
                    System.out.print("Şifrə: ");
                    String pass = sc.nextLine();

                    for (User u : users) {
                        if (u.username.equals(user) && u.password.equals(pass)) {
                            loggedUser = u;
                            System.out.println("Xoş gəldin, " + user);
                            break;
                        }
                    }
                    if (loggedUser == null) {
                        System.out.println("Yanlış istifadəçi və ya şifrə!");
                    }
                }
                else if (choice == 3) {
                    for (Book b : books) {
                        System.out.println(b);
                    }
                }
                else if (choice == 4) {
                    System.out.println("Sağ ol!");
                    break;
                }
            }
            else {
                System.out.println("\n=== XOŞ GƏLDİN " + loggedUser.username + " ===");
                System.out.println("1. Kitabları göstər");
                System.out.println("2. Kitab götür (ISBN ilə)");
                System.out.println("3. Kitab qaytar (ISBN ilə)");
                System.out.println("4. Götürdüyüm kitablar");
                System.out.println("5. Hesabdan çıx");
                System.out.println("6. Çıxış");
                System.out.print("Seçim: ");
                int choice = sc.nextInt(); sc.nextLine();

                if (choice == 1) {
                    for (Book b : books) {
                        System.out.println(b);
                    }
                }
                else if (choice == 2) {
                    System.out.print("Nomre: ");
                    String number = sc.nextLine();
                    Book target = null;
                    for (Book b : books) {
                        if (b.getNumber().equals(number)) {
                            target = b;
                            break;
                        }
                    }
                    if (target == null) {
                        System.out.println("Kitab tapilmadi");
                    } else if (target.isBorrowed) {
                        System.out.println("Kitab artiq goturulub");
                    } else {
                        target.isBorrowed = true;
                        loggedUser.borrowedBooks.add(target);
                        System.out.println("Kitab goturuldu: " + target.title);
                    }
                }
                else if (choice == 3) {
                    System.out.print("Nomre: ");
                    String number = sc.nextLine();
                    Book target = null;
                    for (Book b : loggedUser.borrowedBooks) {
                        if (b.getNumber().equals(number)) {
                            target = b;
                            break;
                        }
                    }
                    if (target == null) {
                        System.out.println("Siz bu kitabi goturmemisiniz!");
                    } else {
                        target.isBorrowed = false;
                        loggedUser.borrowedBooks.remove(target);
                        System.out.println("Kitab qaytarildi: " + target.title);
                    }
                }
                else if (choice == 4) {
                    if (loggedUser.borrowedBooks.isEmpty()) {
                        System.out.println("Hec bir kitab goturmemisiniz");
                    } else {
                        System.out.println("Goturduyunuz kitablar:");
                        for (Book b : loggedUser.borrowedBooks) {
                            System.out.println(" - " + b.title);
                        }
                    }
                }
                else if (choice == 5) {
                    System.out.println("Sag ol, " + loggedUser.username);
                    loggedUser = null;
                }
                else if (choice == 6) {
                    System.out.println("Proqram baglanir...");
                    break;
                }
            }
        }
        sc.close();
    }
}