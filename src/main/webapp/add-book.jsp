
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add New Book</title>
    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f4f6fb;
            color: #1e293b;
        }

        .sidebar {
            width: 240px;
            height: 100vh;
            position: fixed;
            background: #172554;
            padding: 25px 15px;
        }

        .sidebar h2 {
            color: white;
            text-align: center;
            margin-bottom: 30px;
        }

        .sidebar a {
            display: block;
            color: #cbd5e1;
            text-decoration: none;
            padding: 13px 15px;
            border-radius: 6px;
            margin-bottom: 5px;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background: #2563eb;
            color: white;
        }

        .main {
            margin-left: 240px;
            padding: 35px;
        }

        .header {
            margin-bottom: 25px;
        }

        .header h1 {
            color: #172554;
            margin: 0 0 8px;
        }

        .header p {
            color: #64748b;
        }

        .container {
            max-width: 650px;
            background: white;
            padding: 30px;
            border-radius: 12px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.06);
        }

        label {
            display: block;
            margin-top: 18px;
            margin-bottom: 7px;
            color: #334155;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 12px;
            border: 1px solid #cbd5e1;
            border-radius: 6px;
            font-size: 14px;
        }

        input:focus {
            outline: none;
            border-color: #2563eb;
        }

        button {
            margin-top: 25px;
            padding: 12px 22px;
            background: #2563eb;
            color: white;
            border: none;
            border-radius: 6px;
            cursor: pointer;
            font-size: 14px;
        }

        button:hover {
            background: #1d4ed8;
        }

        .back {
            display: inline-block;
            margin-top: 20px;
            color: #2563eb;
            text-decoration: none;
        }
    </style>
</head>

<body>

<div class="sidebar">
    <h2>Library System</h2>

    <a href="dashboard">Dashboard</a>
    <a href="books">Books</a>
    <a href="add-book.jsp" class="active">Add New Book</a>
    <a href="students">Students</a>
    <a href="add-student.jsp">Add New Student</a>
    <a href="libraries">Libraries</a>
    <a href="add-library.jsp">Add New Library</a>
    <a href="categories">Categories</a>
    <a href="add-category.jsp">Add New Category</a>
    <a href="isbns">ISBN Details</a>
    <a href="add-isbn.jsp">Add New ISBN</a>
</div>

<div class="main">

    <div class="header">
        <h1>Add New Book</h1>
        <p>Enter the book details below to add a new book.</p>
    </div>

    <div class="container">

        <form action="addBook" method="post">

            <label>Book Title</label>
            <input type="text" name="title" required>

            <label>Author</label>
            <input type="text" name="author" required>

            <label>ISBN ID</label>
            <input type="number" name="isbnId" required>

            <label>Library ID</label>
            <input type="number" name="libraryId" required>

            <label>Category ID</label>
            <input type="number" name="categoryId" required>

            <button type="submit">Save Book</button>

        </form>

        <a class="back" href="books">← Back to Books</a>

    </div>
</div>

</body>
</html>
