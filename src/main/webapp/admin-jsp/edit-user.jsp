<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Edit User</title>
    <style>
        form { width: 400px; margin: auto; padding: 20px; border: 1px solid #ddd; border-radius: 8px; }
        label { display: block; margin-top: 10px; }
        input, select { width: 100%; padding: 8px; margin-top: 5px; }
        button { margin-top: 15px; background: green; color: white; padding: 10px; border: none; cursor: pointer; width: 100%; }
        button:hover { background: darkgreen; }
        h2 { text-align: center; }
    </style>
</head>
<body>
    <h2>Edit User</h2>
    <form action="AdminUpdateUserServlet" method="post">
        <input type="hidden" name="userId" value="${user.userId}" />

        <label>First Name:</label>
        <input type="text" name="firstName" value="${user.firstName}" required />

        <label>Last Name:</label>
        <input type="text" name="lastName" value="${user.lastName}" required />

        <label>Email:</label>
        <input type="email" name="email" value="${user.email}" required />

        <label>Username:</label>
        <input type="text" name="username" value="${user.username}" required />

        <label>Password:</label>
        <input type="text" name="password" value="${user.password}" required />

        <label>Role:</label>
        <select name="role">
            <option value="user" ${user.role == 'user' ? 'selected' : ''}>User</option>
            <option value="admin" ${user.role == 'admin' ? 'selected' : ''}>Admin</option>
        </select>

        <button type="submit">Update User</button>
    </form>
</body>
</html>
