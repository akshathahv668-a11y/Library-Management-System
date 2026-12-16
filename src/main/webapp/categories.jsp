
<%@ page import="java.util.List" %>
<%@ page import="com.Category" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Manage Categories</title>
    <style>
        * { margin:0; padding:0; box-sizing:border-box; font-family:Arial,sans-serif; }
        body { background:#f4f6fb; }
        .sidebar { width:240px; height:100vh; background:#172554; color:white; padding:25px 18px; position:fixed; top:0; left:0; overflow-y:auto; }
        .sidebar h2 { text-align:center; margin-bottom:35px; }
        .sidebar a { display:block; color:#dbeafe; text-decoration:none; padding:14px; margin-bottom:8px; border-radius:8px; }
        .sidebar a:hover,.sidebar a.active { background:#2563eb; color:white; }
        .main { margin-left:240px; padding:35px; }
        .header { display:flex; justify-content:space-between; align-items:center; margin-bottom:30px; }
        h1,h2 { color:#172554; }
        .subtitle { color:#64748b; margin-top:8px; }
        .add-btn { background:#2563eb; color:white; padding:12px 18px; border-radius:7px; text-decoration:none; }
        .section { background:white; padding:25px; border-radius:12px; box-shadow:0 3px 12px rgba(0,0,0,.05); }
        table { width:100%; border-collapse:collapse; margin-top:20px; }
        th,td { padding:15px; text-align:left; border-bottom:1px solid #e2e8f0; }
        th { background:#eff6ff; color:#1e40af; }
        td { color:#475569; }
        .edit-btn { background:#2563eb; color:white; padding:8px 13px; border-radius:5px; text-decoration:none; }
        .delete-btn { background:#dc2626; color:white; padding:8px 13px; border:0; border-radius:5px; cursor:pointer; }
        .action-form { display:inline; }
        @media(max-width:700px) { .sidebar { width:170px; } .main { margin-left:170px; padding:15px; } }
    </style>
</head>
<body>

<div class="sidebar">
    <h2>📚 My Library</h2>
    <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
    <a href="${pageContext.request.contextPath}/books">Books</a>
    <a href="${pageContext.request.contextPath}/add-book.jsp">Add New Book</a>
    <a href="${pageContext.request.contextPath}/students">Students</a>
    <a href="${pageContext.request.contextPath}/add-student.jsp">Add New Student</a>
    <a href="${pageContext.request.contextPath}/libraries">Libraries</a>
    <a href="${pageContext.request.contextPath}/add-library.jsp">Add New Library</a>
    <a href="${pageContext.request.contextPath}/categories" class="active">Categories</a>
    <a href="${pageContext.request.contextPath}/add-category.jsp">Add New Category</a>
    <a href="${pageContext.request.contextPath}/isbns">ISBN Details</a>
    <a href="${pageContext.request.contextPath}/add-isbn.jsp">Add New ISBN</a>
</div>

<div class="main">
    <div class="header">
        <div>
            <h1>Manage Categories</h1>
            <p class="subtitle">View and manage book categories</p>
        </div>
        <a class="add-btn" href="${pageContext.request.contextPath}/add-category.jsp">+ Add New Category</a>
    </div>

    <div class="section">
        <h2>Category Records</h2>

        <table>
            <tr>
                <th>Category ID</th>
                <th>Category Name</th>
                <th>Actions</th>
            </tr>

            <%
            List<Category> categories = (List<Category>) request.getAttribute("categories");
            if (categories != null && !categories.isEmpty()) {
                for (Category c : categories) {
            %>
            <tr>
                <td><%= c.getId() %></td>
                <td><%= c.getName() %></td>
                <td>
                    <a class="edit-btn" href="${pageContext.request.contextPath}/editCategory?id=<%= c.getId() %>">Edit</a>

                    <form class="action-form"
                          action="${pageContext.request.contextPath}/deleteCategory"
                          method="post"
                          onsubmit="return confirm('Are you sure you want to delete this category?');">
                        <input type="hidden" name="id" value="<%= c.getId() %>">
                        <button class="delete-btn" type="submit">Delete</button>
                    </form>
                </td>
            </tr>
            <%
                }
            } else {
            %>
            <tr><td colspan="3" style="text-align:center;">No categories found.</td></tr>
            <% } %>
        </table>
    </div>
</div>
</body>
</html>
