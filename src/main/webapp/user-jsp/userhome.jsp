<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List"%>
<%@ page import="com.ranjith.beans.Category"%>
<%
List<Category> categories = (List<Category>) request.getAttribute("categories");
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>User Home</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css-file/userhome.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>
	<!-- ✅ Header -->
	<header class="header">
		<div class="logo">Maheshwar Store</div>
		<div class="welcome">Welcome, ${currentUser.firstName}!</div>
		<nav class="nav-links">
			<a href="MyOrdersServlet"><i class="fas fa-shopping-cart"></i>
				Myorders</a> 
				<a href="CartServlet"><i class="fas fa-shopping-cart"></i>
				Cart</a> 
				<a href="Logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
		</nav>
	</header>

	<!-- ✅ Search Bar -->
	<div class="search-bar">
		<form action="SearchServlet" method="get" class="search-form">
			<input type="text" name="query"
				placeholder="Search for products or categories">
			<button type="submit">
				<i class="fas fa-search"></i>
			</button>
		</form>
	</div>


	<!-- ✅ Categories Section -->
	<main class="main-container">
		<h3>Shop by Category</h3>
		<div class="category-grid">
			<%
			if (categories != null) {
				for (Category c : categories) {
			%>
			<div class="category-card">
				<a href="ProductListServlet?cat=<%=c.getCategoryId()%>"> <img
					src="<%=c.getImageUrl()%>" alt="<%=c.getCategoryName()%>"
					class="category-img"> <span><%=c.getCategoryName()%></span>
				</a>
			</div>
			<%
			}
			}
			%>
		</div>
	</main>
</body>
</html>
