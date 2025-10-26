import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private static final String URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String USER = "user";
    private static final String PASSWORD = "password";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Database driver not found", e);
        }
    }

    // INSERT операции
    public void addBook(String title, String author, int year, String genre) throws SQLException {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(
                     "INSERT INTO books(title, author, published_year, genre) VALUES (?,?,?,?)")) {
            stmt.setString(1, title);
            stmt.setString(2, author);
            stmt.setInt(3, year);
            stmt.setString(4, genre);
            stmt.executeUpdate();
        }
    }

    // GET операции
    public List<String> getBorrowedBooks(int readerId) throws SQLException {
        List<String> result = new ArrayList<>();
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement stmt = conn.prepareStatement(
                     "SELECT b.title FROM borrowed_books bb " +
                             "JOIN books b ON bb.book_id = b.book_id " +
                             "WHERE bb.reader_id = ? AND bb.status = 'borrowed'")) {

            stmt.setInt(1, readerId);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                result.add(rs.getString("title"));
            }
        }
        return result;
    }
}
