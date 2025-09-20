<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>User Login</title>
<style>
body {
	font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
	background: linear-gradient(135deg, #6C63FF, #3A8DFF);
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
}

.login-container {
	background-color: white;
	padding: 40px;
	border-radius: 15px;
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
	width: 350px;
	text-align: center;
}

h1 {
	margin-bottom: 25px;
	color: #333;
}

input[type="text"], input[type="password"] {
	width: 100%;
	padding: 12px 15px;
	margin: 10px 0;
	border: 1px solid #ccc;
	border-radius: 8px;
	font-size: 16px;
}

input[type="submit"] {
	width: 100%;
	padding: 12px;
	border: none;
	border-radius: 8px;
	background-color: #6C63FF;
	color: white;
	font-size: 16px;
	cursor: pointer;
	margin-top: 15px;
	transition: background-color 0.3s ease;
}

input[type="submit"]:hover {
	background-color: #574bff;
}

.register-link {
	margin-top: 15px;
	display: block;
	color: #3A8DFF;
	text-decoration: none;
	font-size: 14px;
}

.register-link:hover {
	text-decoration: underline;
}
</style>
</head>
<body>
	<div class="login-container">
		<h1>Login</h1>
		<form method="post" action="Login">
			<input type="text" name="userName" placeholder="Username" required>
			<input type="password" name="password" placeholder="Password"
				required> <input type="submit" value="Login">
		</form>
		<a class="register-link" href="Registration.jsp">Don't have an account? Register</a>
	</div>
</body>
</html>
