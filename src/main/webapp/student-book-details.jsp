
<%@ page import="java.util.List" %>
<%@ page import="com.Student" %>
<%@ page import="com.Book" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Book Details</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6fb;
            margin: 0;
            padding: 30px;
        }

        h2 {
            color: #26345c;
            margin-bottom: 25px;
        }

        .container {
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.08);
            overflow-x: auto;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            min-width: 700px;
        }

        th {
            background: #26345c;
            color: white;
            padding: 14px;
            text-align: left;
        }

        td {
            padding: 14px;
            border-bottom: 1px solid #ddd;
            color: #333;
        }

        tr:hover {
            background: #f1f4fa;
        }

        .back {
            display: inline-block;
            margin-bottom: 20px;
            background: #26345c;
            color: white;
            padding: 10px 18px;
            text-decoration: none;
            border-radius: 6px;
        }

        .empty {
            text-align: center;
            padding: 20px;
        }
    </style>
</head>

<body>

<a href="dashboard" class="back">Back to Dashboard</a>

<h2>Student Book Details</h2>

<div class="container">

<table>
    <tr>
        <th>Student Name</th>
        <th>Book Name</th>
        <th>Author</th>
        <th>ISBN Number</th>
        <th>Library</th>
        <th>Category</th>
    </tr>

<%
    List<Student> students =
        (List<Student>) request.getAttribute("students");

    boolean found = false;

    if (students != null) {
        for (Student student : students) {

            if (student.getBook() != null) {
                for (Book book : student.getBook()) {

                    found = true;
%>
    <tr>
        <td><%= student.getName() %></td>
        <td><%= book.getTitle() %></td>
        <td><%= book.getAuthor() %></td>
        <td><%= book.getIsbn() != null ? book.getIsbn().getNum() : "-" %></td>
        <td><%= book.getLib() != null ? book.getLib().getName() : "-" %></td>
        <td><%= book.getCat() != null ? book.getCat().getName() : "-" %></td>
    </tr>
<%
                }
            }
        }
    }

    if (!found) {
%>
    <tr>
        <td colspan="6" class="empty">
            No student book details found.
        </td>
    </tr>
<%
    }
%>

</table>

</div>

</body>
</html>
