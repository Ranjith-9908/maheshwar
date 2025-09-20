<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>User Registration</title>
<style>
body {
	font-family: 'Segoe UI', sans-serif;
	background: linear-gradient(135deg, #FF6C63, #FF3A8D);
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
	margin: 0;
}

.register-container {
	background-color: white;
	padding: 30px;
	border-radius: 15px;
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.2);
	width: 350px;
	text-align: center;
}

h2 {
	margin-bottom: 20px;
	color: #333;
}

input[type="text"], input[type="password"], input[type="email"] {
	width: 100%;
	padding: 12px;
	margin: 8px 0;
	border: 1px solid #ccc;
	border-radius: 8px;
	font-size: 16px;
}

input[type="submit"] {
	width: 100%;
	padding: 12px;
	border: none;
	border-radius: 8px;
	background-color: #FF6C63;
	color: white;
	font-size: 16px;
	cursor: pointer;
	margin-top: 15px;
	transition: background-color 0.3s ease;
}

input[type="submit"]:hover {
	background-color: #e85b54;
}

.login-link {
	margin-top: 15px;
	display: block;
	color: #FF3A8D;
	text-decoration: none;
	font-size: 14px;
}

.login-link:hover {
	text-decoration: underline;
}
</style>
</head>
<body>
	<div class="register-container">
		<h2>Registration</h2>
		<%
		String errorMsg = (String) request.getAttribute("errorMsg");
		if (errorMsg != null) {
		%>
		<p style="color: red; font-weight: bold; text-align: center;"><%=errorMsg%></p>
		<%
		}
		String success = request.getParameter("success");
		if ("1".equals(success)) {
		%>
		<p style="color: green; font-weight: bold; text-align: center;">Registration
			successful! Please login.</p>
		<%
		}
		%>

		<form method="post" action="Register">
			<input type="text" name="firstName" placeholder="First Name" required>
			<input type="text" name="lastName" placeholder="Last Name" required>
			<input type="email" name="email" placeholder="Email" required>
			<input type="text" name="username" placeholder="Username" required>
			<input type="password" name="password" placeholder="Password"
				required>

			<!-- Hidden role (default = customer) -->
			<input type="hidden" name="role" value="customer"> <input
				type="submit" value="Register">
		</form>
		<a class="login-link" href="login.jsp">Already have an account?
			Login</a>
	</div>
</body>
</html>
