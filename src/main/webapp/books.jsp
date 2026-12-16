
<%@ page import="java.util.List" %>
<%@ page import="com.Book" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Books</title>

    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
            font-family: Arial, sans-serif;
        }

        body {
            background: #f4f6fb;
            display: flex;
        }

        .sidebar {
            width: 240px;
            height: 100vh;
            background: #172554;
            color: white;
            padding: 25px 18px;
            position: fixed;
            overflow-y: auto;
        }

        .sidebar h2 {
            text-align: center;
            margin-bottom: 35px;
        }

        .sidebar a {
            display: block;
            color: #dbeafe;
            text-decoration: none;
            padding: 14px;
            margin-bottom: 8px;
            border-radius: 8px;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background: #2563eb;
            color: white;
        }

        .main {
            margin-left: 240px;
            width: calc(100% - 240px);
            padding: 35px;
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
        }

        h1 {
            color: #172554;
        }

        .add-btn {
            background: #2563eb;
            color: white;
            padding: 12px 20px;
            text-decoration: none;
            border-radius: 7px;
        }

        .section {
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.05);
        }

        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 20px;
        }

        th, td {
            padding: 16px;
            text-align: left;
            border-bottom: 1px solid #e2e8f0;
        }

        th {
            background: #eff6ff;
            color: #1e40af;
        }

        td {
            color: #475569;
        }

        .edit-btn {
            background: #2563eb;
            color: white;
            padding: 8px 14px;
            border: none;
            border-radius: 5px;
            text-decoration: none;
        }

        .delete-btn {
            background: #dc2626;
            color: white;
            padding: 8px 14px;
            border: none;
            border-radius: 5px;
            cursor: pointer;
        }

        .action-form {
            display: inline;
        }
    </style>
</head>

<body>

<div class="sidebar">
    <h2>📚 My Library</h2>

    <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
    <a href="${pageContext.request.contextPath}/books" class="active">Books</a>
    <a href="${pageContext.request.contextPath}/add-book.jsp">Add New Book</a>
    <a href="${pageContext.request.contextPath}/students">Students</a>
    <a href="${pageContext.request.contextPath}/add-student.jsp">Add New Student</a>
    <a href="${pageContext.request.contextPath}/libraries">Libraries</a>
    <a href="${pageContext.request.contextPath}/add-library.jsp">Add New Library</a>
    <a href="${pageContext.request.contextPath}/categories">Categories</a>
    <a href="${pageContext.request.contextPath}/add-category.jsp">Add New Category</a>
    <a href="${pageContext.request.contextPath}/isbns">ISBN Details</a>
    <a href="${pageContext.request.contextPath}/add-isbn.jsp">Add New ISBN</a>
</div>

<div class="main">

    <div class="header">
        <div>
            <h1>Manage Books</h1>
            <p style="color:#64748b; margin-top:8px;">
                View and manage your library books
            </p>
        </div>

        <a class="add-btn"
           href="${pageContext.request.contextPath}/add-book.jsp">
            + Add New Book
        </a>
    </div>

    <div class="section">

        <h2 style="color:#172554;">Book Records</h2>

        <table>
            <tr>
                <th>Book ID</th>
                <th>Title</th>
                <th>Author</th>
                <th>Actions</th>
            </tr>

            <%
                List<Book> books =
                    (List<Book>) request.getAttribute("books");

                if (books != null && !books.isEmpty()) {
                    for (Book b : books) {
            %>

            <tr>
                <td><%= b.getId() %></td>
                <td><%= b.getTitle() %></td>
                <td><%= b.getAuthor() %></td>

                <td>
                    <a class="edit-btn"
                       href="${pageContext.request.contextPath}/editBook?id=<%= b.getId() %>">
                        Edit
                    </a>

                    <form class="action-form"
                          action="${pageContext.request.contextPath}/deleteBook"
                          method="post"
                          onsubmit="return confirm('Are you sure you want to delete this book?');">

                        <input type="hidden"
                               name="bookId"
                               value="<%= b.getId() %>">

                        <button class="delete-btn" type="submit">
                            Delete
                        </button>
                    </form>
                </td>
            </tr>

            <%
                    }
                } else {
            %>

            <tr>
                <td colspan="4" style="text-align:center;">
                    No books found.
                </td>
            </tr>

            <%
                }
            %>

        </table>
    </div>

</div>

</body>
</html>
