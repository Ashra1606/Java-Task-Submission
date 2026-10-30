class Books {
    int bookId;
    String bookName;
    String bookAuthor;
    String yearOfPub;
    float price;
    String status;

    public Books(int bookId, String bookName, String bookAuthor, String yearOfPub, float price, String status) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.bookAuthor = bookAuthor;
        this.yearOfPub = yearOfPub;
        this.price = price;
        this.status = status;
    }

    public void addNewBooks() {
        System.out.println("Adding new book: " + bookName);
    }

    public void deleteBooks() {
        System.out.println("Deleting book: " + bookName);
    }

    public void displayBookDetails() {
        System.out.println("ID: " + bookId + ", Name: " + bookName + ", Author: " + bookAuthor + ", Price: " + price);
    }

    public void inquiryBook() {
        System.out.println("Inquiring about book: " + bookName);
    }
}

class Librarian {
    int id;
    String name;

    public Librarian(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public boolean searchBook(String name) {
        System.out.println("Searching for book: " + name);
        return true;
    }

    public boolean verifyMember(int id) {
        System.out.println("Verifying member ID: " + id);
        return true;
    }

    public void orderBooks() {
        System.out.println("Ordering books...");
    }

    public void sellBooks() {
        System.out.println("Selling books...");
    }
}

class Publisher {
    int id;
    String name;
    String address;
    int phoneNo;

    public Publisher(int id, String name, String address, int phoneNo) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.phoneNo = phoneNo;
    }

    public void addPub() {
        System.out.println("Adding publisher: " + name);
    }

    public void modifyPub() {
        System.out.println("Modifying publisher: " + name);
    }

    public void deletePub() {
        System.out.println("Deleting publisher: " + name);
    }

    public void orderStatus() {
        System.out.println("Checking order status...");
    }
}

class User {
    int userId;
    String userName;
    String userAddress;
    int phoneNo;

    public User(int userId, String userName, String userAddress, int phoneNo) {
        this.userId = userId;
        this.userName = userName;
        this.userAddress = userAddress;
        this.phoneNo = phoneNo;
    }

    public void returnBooks() {
        System.out.println(userName + " is returning a book.");
    }

    public int payFine(String date) {
        System.out.println("Calculating fine for " + userName);
        return 0;
    }

    public void addNewUser() {
        System.out.println("Adding new user: " + userName);
    }

    public void deleteUser() {
        System.out.println("Deleting user: " + userName);
    }

    public void updateDetails() {
        System.out.println("Updating details for: " + userName);
    }

    public void bookPurchase() {
        System.out.println(userName + " is purchasing a book.");
    }
}

public class PracticeProblem06{
    public static void main(String[] args) {
        Books b = new Books(1, "Java Programming", "John Doe", "2023", 45.5f, "Available");
        Librarian l = new Librarian(101, "Alice");
        Publisher p = new Publisher(201, "Tech Press", "New York", 123456789);
        User u = new User(301, "Bob", "123 Main St", 987654321);

        b.displayBookDetails();
        l.searchBook("Java Programming");
        p.addPub();
        u.bookPurchase();
    }
}
