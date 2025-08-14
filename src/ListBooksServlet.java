import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/books")
public class ListBooksServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><head><title>Books</title><link rel='stylesheet' href='style.css'></head><body>");
        out.println("<h1>Online Book Store</h1>");
        out.println("<form method='get'><input name='q' placeholder='Search by title or author'/> <button type='submit'>Search</button></form>");
        String q = req.getParameter("q");
        String sql = "SELECT id, title, author, price FROM books";
        if (q != null && !q.trim().isEmpty()) {
            sql += " WHERE title LIKE ? OR author LIKE ?";
        }
        try (Connection con = DB.get();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (q != null && !q.trim().isEmpty()) {
                ps.setString(1, "%" + q + "%");
                ps.setString(2, "%" + q + "%");
            }
            ResultSet rs = ps.executeQuery();
            out.println("<table><tr><th>ID</th><th>Title</th><th>Author</th><th>Price</th></tr>");
            while (rs.next()) {
                out.println("<tr><td>"+rs.getInt("id")+"</td><td>"+rs.getString("title")+"</td><td>"+rs.getString("author")+"</td><td>"+rs.getBigDecimal("price")+"</td></tr>");
            }
            out.println("</table>");
        } catch (SQLException e) {
            out.println("<p>Error: " + e.getMessage() + "</p>");
        }
        out.println("</body></html>");
    }
}
