<%@ page import="java.util.List" %>
<%@ page import="com.Book" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Library Management System</title>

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

        /* Sidebar */
		.sidebar {
		    width: 240px;
		    height: 100vh;
		    background: #172554;
		    color: white;
		    padding: 25px 18px;
		    position: fixed;
		    top: 0;
		    left: 0;
		    overflow-y: auto;
		}
        .sidebar h2 {
            text-align: center;
            margin-bottom: 40px;
        }

        .sidebar a {
            display: block;
            color: #dbeafe;
            text-decoration: none;
            padding: 15px;
            margin-bottom: 8px;
            border-radius: 8px;
        }

        .sidebar a:hover,
        .sidebar a.active {
            background: #2563eb;
            color: white;
        }

        /* Main content */
        .main {
            margin-left: 240px;
            width: calc(100% - 240px);
            padding: 30px;
        }

        .header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 30px;
        }

        .header h1 {
            color: #172554;
        }

        .header span {
            color: #64748b;
        }

        /* Statistics */
        .cards {
            display: grid;
            grid-template-columns: repeat(4, 1fr);
            gap: 20px;
            margin-bottom: 35px;
        }

        .card {
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.05);
        }

        .card h3 {
            color: #64748b;
            font-size: 15px;
            margin-bottom: 15px;
        }

        .card h2 {
            color: #172554;
            font-size: 30px;
        }

        /* Table */
        .section {
            background: white;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.05);
        }

        .section h2 {
            color: #172554;
            margin-bottom: 20px;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 15px;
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

        @media (max-width: 900px) {
            .cards {
                grid-template-columns: repeat(2, 1fr);
            }
        }

        @media (max-width: 600px) {
            .sidebar {
                width: 160px;
            }

            .main {
                margin-left: 160px;
                width: calc(100% - 160px);
                padding: 15px;
            }

            .cards {
                grid-template-columns: 1fr;
            }
        }
    </style>
</head>

<body>

    <!-- Sidebar -->
    <div class="sidebar">
        <h2>📚 My Library</h2>


		<a href="dashboard" class="active">Dashboard</a>
		
		<a href="books">Books</a>
		<a href="add-book.jsp">Add New Book</a>
		<a href="students">Students</a>
		<a href="add-student.jsp">Add New Student</a>
		<a href="studentBookDetails">Student Book Details</a>
		<a href="libraries">Libraries</a>
		<a href="add-library.jsp">Add New Library</a>
		<a href="categories">Categories</a>
		<a href="add-category.jsp">Add New Category</a>
		<a href="isbns">ISBN Details</a>
		<a href="add-isbn.jsp">Add New ISBN</a>

    </div>

    <!-- Main Dashboard -->
    <div class="main">

        <div class="header">
            <div>
                <h1>Dashboard</h1>
                <span>Welcome to Library Management System</span>
            </div>

            <span>Admin</span>
        </div>

        <!-- Statistics Cards -->
        <div class="cards">

			<div class="card">
			    <h3>Total Books</h3>
			    <h2><%= request.getAttribute("totalBooks") != null
			        ? request.getAttribute("totalBooks") : 0 %></h2>
			</div>

            <div class="card">
                <h3>Total Students</h3>
                <h2>${totalStudents}</h2>
            </div>

            <div class="card">
                <h3>Total Libraries</h3>
                <h2>${totalLibraries}</h2>
            </div>

            <div class="card">
                <h3>Total Categories</h3>
                <h2>${totalCategories}</h2>
            </div>

        </div>

        <!-- Recent Books -->
        <div class="section">
            <h2>Recent Books</h2>

            <table>
                <thead>
                    <tr>
                        <th>Book ID</th>
                        <th>Book Title</th>
                        <th>Author</th>
                        <th>Category ID</th>
                    </tr>
                </thead>


				<tbody>
				<%
				List<Book> recentBooks =
				    (List<Book>) request.getAttribute("recentBooks");

				if (recentBooks != null && !recentBooks.isEmpty()) {
				    for (Book b : recentBooks) {
				%>
				    <tr>
				        <td><%= b.getId() %></td>
				        <td><%= b.getTitle() %></td>
				        <td><%= b.getAuthor() %></td>
				        <td><%= b.getCat() != null
				                ? b.getCat().getId() : "-" %></td>
				    </tr>
				<%
				    }
				} else {
				%>
				    <tr>
				        <td colspan="4">No books found.</td>
				    </tr>
				<%
				}
				%>
				</tbody>

            </table>
        </div>

    </div>

</body>
</html>
