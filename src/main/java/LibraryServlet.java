import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;
import java.util.List;



@WebServlet("/library")
public class LibraryServlet extends HttpServlet {
    private LibraryService libraryService = new LibraryService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Добавление книг
        try {
            libraryService.addBook("1984", "Оруэлл", 1949, "Антиутопия");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        try {
            libraryService.addBook("Мастер и Маргарита", "Булгаков", 1966, "Роман");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body><h3>Данные успешно добавлены!</h3></body></html>");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int readerId = Integer.parseInt(request.getParameter("readerId"));
        List<String> books = null;
        try {
            books = libraryService.getBorrowedBooks(readerId);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Книги читателя ID:" + readerId + "</h2>");
        out.println("<ul>");
        for (String book : books) {
            out.println("<li>" + book + "</li>");
        }
        out.println("</ul></body></html>");
    }


}
