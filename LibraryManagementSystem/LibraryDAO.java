

// ===================== DAO =====================
// File: LibraryDAO.java
import java.sql.*;
import java.time.*;

public class LibraryDAO {

    public void issueBook(int bookId, int memberId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE books SET available=false WHERE id=?"
        );
        ps.setInt(1, bookId);
        ps.executeUpdate();

        PreparedStatement ps2 = con.prepareStatement(
            "INSERT INTO issued_books(book_id, member_id, issue_date) VALUES(?,?,?)"
        );
        ps2.setInt(1, bookId);
        ps2.setInt(2, memberId);
        ps2.setDate(3, Date.valueOf(LocalDate.now()));
        ps2.executeUpdate();
        con.close();
    }

    public double returnBook(int bookId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT issue_date FROM issued_books WHERE book_id=?"
        );
        ps.setInt(1, bookId);
        ResultSet rs = ps.executeQuery();

        double fine = 0;
        if (rs.next()) {
            LocalDate issueDate = rs.getDate("issue_date").toLocalDate();
            long days = ChronoUnit.DAYS.between(issueDate, LocalDate.now());
            if (days > 7) fine = (days - 7) * 5; // ₹5 per day
        }

        PreparedStatement ps2 = con.prepareStatement(
            "UPDATE books SET available=true WHERE id=?"
        );
        ps2.setInt(1, bookId);
        ps2.executeUpdate();

        PreparedStatement ps3 = con.prepareStatement(
            "DELETE FROM issued_books WHERE book_id=?"
        );
        ps3.setInt(1, bookId);
        ps3.executeUpdate();
        con.close();

        return fine;
    }
}


