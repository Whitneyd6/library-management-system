import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// Book class
class Book {
    private String title;
    private boolean isBorrowed;

    public Book(String title) {
        this.title = title;
        this.isBorrowed = false;
    }

    public String getTitle() { return title; }
    public boolean isBorrowed() { return isBorrowed; }
    public void borrow() { isBorrowed = true; }
    public void returned() { isBorrowed = false; }
}

// Member class
class Member {
    private String name;
    private ArrayList<Book> borrowedBooks;

    public Member(String name) {
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    public String getName() { return name; }

    public boolean borrowBook(Book book) {
        if (borrowedBooks.size() >= 3) {
            return false; 
        }
        if (!book.isBorrowed()) {
            borrowedBooks.add(book);
            book.borrow();
            return true;
        }
        return false;
    }

    public boolean returnBook(Book book) {
        if (borrowedBooks.remove(book)) {
            book.returned();
            return true;
        }
        return false;
    }

    public ArrayList<Book> getBorrowedBooks() { return borrowedBooks; }
}

// Library class
class Library {
    private ArrayList<Book> books;

    public Library() {
        books = new ArrayList<>();
    }

    public void addBook(Book book) { books.add(book); }
    public ArrayList<Book> getBooks() { return books; }
}

public class LibraryGUI {
    public static void main(String[] args) {
        // Create library and books
        Library library = new Library();
        library.addBook(new Book("Harry Potter"));
        library.addBook(new Book("The Hobbit"));
        library.addBook(new Book("1984"));
        library.addBook(new Book("The Alchemist"));

        // Create member
        Member member = new Member("Whitney");

        // Create main frame
        JFrame frame = new JFrame("Library Management System");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.getContentPane().setBackground(Color.LIGHT_GRAY);

        // Title label
        JLabel titleLabel = new JLabel("Welcome to the Library");
        titleLabel.setBounds(180, 20, 300, 30);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setForeground(Color.BLUE);
        frame.add(titleLabel);

        // Info label
        JLabel infoLabel = new JLabel("<html>Member: " + member.getName() + "<br>Borrow up to 3 books</html>");
        infoLabel.setBounds(20, 60, 300, 50);
        infoLabel.setForeground(Color.MAGENTA);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        frame.add(infoLabel);

        // List of books
        JLabel booksLabel = new JLabel("Books in Library:");
        booksLabel.setBounds(20, 120, 200, 20);
        booksLabel.setFont(new Font("Arial", Font.BOLD, 16));
        booksLabel.setForeground(Color.DARK_GRAY);
        frame.add(booksLabel);

        JTextArea booksArea = new JTextArea();
        booksArea.setBounds(20, 150, 250, 200);
        booksArea.setEditable(false);
        booksArea.setBackground(Color.WHITE);
        booksArea.setForeground(Color.BLACK);
        updateBooksArea(booksArea, library);
        frame.add(booksArea);

        // Borrow button
        JButton borrowButton = new JButton("Borrow First Available Book");
        borrowButton.setBounds(300, 150, 250, 40);
        borrowButton.setBackground(Color.GREEN);
        borrowButton.setForeground(Color.BLACK);
        frame.add(borrowButton);

        // Return button
        JButton returnButton = new JButton("Return Last Borrowed Book");
        returnButton.setBounds(300, 220, 250, 40);
        returnButton.setBackground(Color.RED);
        returnButton.setForeground(Color.WHITE);
        frame.add(returnButton);

        // Status label
        JLabel statusLabel = new JLabel("");
        statusLabel.setBounds(300, 280, 250, 100);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setForeground(Color.MAGENTA);
        frame.add(statusLabel);

        // Borrow action
        borrowButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                boolean borrowed = false;
                for (Book book : library.getBooks()) {
                    if (!book.isBorrowed()) {
                        if (member.borrowBook(book)) {
                            statusLabel.setText("Borrowed: " + book.getTitle());
                        } else {
                            statusLabel.setText("Cannot borrow more than 3 books");
                        }
                        borrowed = true;
                        break;
                    }
                }
                if (!borrowed) {
                    statusLabel.setText("No available books to borrow");
                }
                updateBooksArea(booksArea, library);
            }
        });

        // Return action
        returnButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ArrayList<Book> borrowed = member.getBorrowedBooks();
                if (!borrowed.isEmpty()) {
                    Book lastBook = borrowed.get(borrowed.size() - 1);
                    member.returnBook(lastBook);
                    statusLabel.setText("Returned: " + lastBook.getTitle());
                } else {
                    statusLabel.setText("No books to return!");
                }
                updateBooksArea(booksArea, library);
            }
        });

        frame.setVisible(true);
    }

    // Helper method to update the books display area
    private static void updateBooksArea(JTextArea area, Library library) {
        StringBuilder sb = new StringBuilder();
        for (Book book : library.getBooks()) {
            sb.append(book.getTitle());
            sb.append(book.isBorrowed() ? " (Borrowed)" : " (Available)");
            sb.append("\n");
        }
        area.setText(sb.toString());
    }
}
