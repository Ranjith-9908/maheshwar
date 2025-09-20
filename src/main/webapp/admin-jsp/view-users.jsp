<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Users</title>
    <style>
        table { width: 90%; margin: auto; border-collapse: collapse; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: center; }
        th { background-color: #333; color: white; }
        .btn-delete { background: red; color: white; padding: 5px 10px; border: none; cursor: pointer; }
        .btn-edit { background: green; color: white; padding: 5px 10px; border: none; cursor: pointer; }
    </style>
</head>
<body>
    <h2 style="text-align:center;">User Management</h2>

    <c:if test="${not empty error}">
        <p style="color:red; text-align:center;">${error}</p>
    </c:if>
    <c:if test="${param.success eq 'deleted'}">
        <p style="color:green; text-align:center;">User deleted successfully.</p>
    </c:if>
    <c:if test="${param.error eq 'notDeleted'}">
        <p style="color:red; text-align:center;">User deletion failed.</p>
    </c:if>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>First</th>
                <th>Last</th>
                <th>Email</th>
                <th>Username</th>
                <th>Role</th>
                <th>Created</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
        <c:forEach var="user" items="${users}">
            <tr>
                <td>${user.userId}</td>
                <td>${user.firstName}</td>
                <td>${user.lastName}</td>
                <td>${user.email}</td>
                <td>${user.username}</td>
                <td>${user.role}</td>
                <td>${user.createdAt}</td>
                <td>
                    <!-- Edit Button (future servlet) -->
                    <form action="AdminUpdateUserServlet" method="get" style="display:inline;">
                        <input type="hidden" name="userId" value="${user.userId}">
                        <button type="submit" class="btn-edit">Edit</button>
                    </form>

                    <!-- Delete Button -->
                    <form action="AdminDeleteUserServlet" method="post" style="display:inline;">
                        <input type="hidden" name="userId" value="${user.userId}">
                        <button type="submit" class="btn-delete"
                            onclick="return confirm('Are you sure you want to delete this user?');">
                            Delete
                        </button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</body>
</html>
