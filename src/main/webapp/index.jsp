<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="mygroup.myfirsthibernet.demohib.Models.Book" %>
<!DOCTYPE html>
<html>
<head>
    <title>Библиотека книг</title>
</head>
<body>

<%
    Book book = (Book) request.getAttribute("book");
    boolean isEdit = book != null;
%>

<h2><%= isEdit ? "Редактировать книгу" : "Добавить книгу" %></h2>

<form method="post" action="books-servlet">
    <input type="hidden" name="action" value="<%= isEdit ? "update" : "insert" %>">
    <% if (isEdit) { %>
    <input type="hidden" name="id" value="<%= book.getId() %>">
    <% } %>
    <table>
        <tr>
            <td>Название:</td>
            <td><input type="text" name="title" required
                       value="<%= isEdit ? book.getTitle() : "" %>"></td>
        </tr>
        <tr>
            <td>Автор:</td>
            <td><input type="text" name="author" required
                       value="<%= isEdit ? book.getAuthor() : "" %>"></td>
        </tr>
        <tr>
            <td>Жанр:</td>
            <td><input type="text" name="genre" required
                       value="<%= isEdit ? book.getGenre() : "" %>"></td>
        </tr>
        <tr>
            <td>Страниц:</td>
            <td><input type="number" name="pages" required min="1"
                       value="<%= isEdit ? book.getPages() : "" %>"></td>
        </tr>
        <tr>
            <td>Описание:</td>
            <td><textarea name="description" rows="3" cols="30"><%= isEdit ? book.getDescription() : "" %></textarea></td>
        </tr>
        <tr>
            <td>Год выпуска:</td>
            <td><input type="number" name="releaseYear" required min="1"
                       value="<%= isEdit ? book.getReleaseYear() : "" %>"></td>
        </tr>
        <tr>
            <td></td>
            <td>
                <input type="submit" value="<%= isEdit ? "Сохранить" : "Добавить" %>">
                &nbsp;<a href="books-servlet">Отмена</a>
            </td>
        </tr>
    </table>
</form>

</body>
</html>
