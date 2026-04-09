import java.sql.*;
import java.util.ArrayList;

public class BookManager {
    String url = "jdbc:postgresql://localhost:5432/hwss1703";
    String username = "postgres";
    String password = "123456";
    private Connection connect() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
    public void add_book(Book book) {
        String sql = "{ ? = call add_book(?, ?, ?, ?::decimal) }";
        try (Connection con = connect();
            CallableStatement cs = con.prepareCall(sql)
        ) {
            cs.registerOutParameter(1, Types.BOOLEAN);
            cs.setString(2, book.getTitle());
            cs.setString(3, book.getAuthor());
            cs.setInt(4, book.getPublished_year());
            cs.setDouble(5, book.getPrice());
            cs.execute();

            if (cs.getBoolean(1)) System.out.println("Book added successfully");
            else System.out.println("Book add failed");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void update_book(int id, Book book) {
        String sql = "call update_book(?, ?, ?, ?, ?::decimal)";
        try (Connection con = connect();
            CallableStatement cs = con.prepareCall(sql)
        ) {
            cs.setInt(1, id);
            cs.setString(2, book.getTitle());
            cs.setString(3, book.getAuthor());
            cs.setInt(4, book.getPublished_year());
            cs.setDouble(5, book.getPrice());
            cs.execute();
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void delete_book(int id) {
        String sql = "call delete_book(?)";
        try (Connection con = connect();
            CallableStatement cs = con.prepareCall(sql)
        ) {
            cs.setInt(1, id);
            cs.execute();
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public ArrayList<Book> find_books_by_author(String author) {
        String sql = "select * from find_books_by_author(?)";
        ArrayList<Book> books = new ArrayList<>();
        try (Connection con = connect();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {
            ps.setString(1, author);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                books.add(new Book(
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("published_year"),
                        rs.getDouble("price")
                ));
            }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return books;
    }
    public void list_all_books() {
        String sql = "select * from list_all_books()";
        try (Connection con = connect();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {
            System.out.println("--- Library Book List ---");
            while (rs.next()) {
                System.out.printf("ID: %d | Title: %s | Author: %s | Year: %d | Price: %.2f\n",
                        rs.getInt("id"), rs.getString("title"), rs.getString("author"),
                        rs.getInt("published_year"), rs.getDouble("price"));
            }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
