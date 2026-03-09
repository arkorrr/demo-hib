package mygroup.myfirsthibernet.demohib;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import mygroup.myfirsthibernet.demohib.Models.Book;
import mygroup.myfirsthibernet.demohib.ModelsDao.BookDao;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "BookServlet", value = "/books-servlet")
public class BookServlet extends HttpServlet {
    private final BookDao dao = new BookDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");

        if ("edit".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            Book book = dao.getAll().stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
            req.setAttribute("book", book);
            req.getRequestDispatcher("index.jsp").forward(req, resp);
        } else {
            List<Book> books = dao.getAll();
            req.setAttribute("listBooks", books);
            req.getRequestDispatcher("list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String action = req.getParameter("action");

        if ("insert".equals(action)) {
            Book book = new Book();
            book.setTitle(req.getParameter("title"));
            book.setAuthor(req.getParameter("author"));
            book.setGenre(req.getParameter("genre"));

            String yearParam = req.getParameter("releaseYear");
            if (yearParam != null && !yearParam.isEmpty()) {
                book.setReleaseYear(Integer.parseInt(yearParam));
            }

            String pagesParam = req.getParameter("pages");
            if (pagesParam != null && !pagesParam.isEmpty()) {
                book.setPages(Integer.parseInt(pagesParam));
            }

            book.setDescription(req.getParameter("description"));
            dao.save(book);
            resp.sendRedirect("books-servlet");

        } else if ("update".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            Book book = dao.getAll().stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);

            if (book != null) {
                String title = req.getParameter("title");
                if (title != null && !title.isEmpty()) book.setTitle(title);

                String author = req.getParameter("author");
                if (author != null && !author.isEmpty()) book.setAuthor(author);

                String genre = req.getParameter("genre");
                if (genre != null && !genre.isEmpty()) book.setGenre(genre);

                String yearParam = req.getParameter("releaseYear");
                if (yearParam != null && !yearParam.isEmpty()) {
                    book.setReleaseYear(Integer.parseInt(yearParam));
                }

                String pagesParam = req.getParameter("pages");
                if (pagesParam != null && !pagesParam.isEmpty()) {
                    book.setPages(Integer.parseInt(pagesParam));
                }

                String description = req.getParameter("description");
                if (description != null && !description.isEmpty()) book.setDescription(description);

                dao.update(book);
            }
            resp.sendRedirect("books-servlet");

        } else if ("delete".equals(action)) {
            Long id = Long.parseLong(req.getParameter("id"));
            dao.delete(id);
            resp.sendRedirect("books-servlet");
        }
    }
}
