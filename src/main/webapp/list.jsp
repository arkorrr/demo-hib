<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="mygroup.myfirsthibernet.demohib.Models.Book" %>
<!DOCTYPE html>
<html>
<head>
    <title>Список книг</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { border-collapse: collapse; width: 100%; }
        th, td { border: 1px solid #999; padding: 6px 10px; text-align: left; }
    </style>
</head>
<body>

<h2>Библиотека книг</h2>

<a href="index.jsp">Добавить книгу</a>
<hr>

<h3>Список книг</h3>
<%
    List<Book> books = (List<Book>) request.getAttribute("listBooks");
%>

<table>
    <tr>
        <th>ID</th>
        <th>Название</th>
        <th>Автор</th>
        <th>Жанр</th>
        <th>Страниц</th>
        <th>Год выпуска</th>
        <th>Описание</th>
        <th>Действия</th>
    </tr>
    <% if (books == null || books.isEmpty()) { %>
    <tr><td colspan="8">Книги не найдены</td></tr>
    <% } else {
        for (Book b : books) { %>
    <tr>
        <td><%= b.getId() %></td>
        <td><%= b.getTitle() %></td>
        <td><%= b.getAuthor() %></td>
        <td><%= b.getGenre() %></td>
        <td><%= b.getPages() %></td>
        <td><%= b.getReleaseYear() %></td>
        <td><%= b.getDescription() %></td>
        <td>
            <a href="books-servlet?action=edit&id=<%= b.getId() %>">Изменить</a>
            &nbsp;|&nbsp;
            <form method="post" action="books-servlet" style="display:inline;" onsubmit="return confirm('Удалить?');">
                <input type="hidden" name="action" value="delete">
                <input type="hidden" name="id" value="<%= b.getId() %>">
                <input type="submit" value="Удалить">
            </form>
        </td>
    </tr>
    <% } } %>
</table>

</body>
</html>
