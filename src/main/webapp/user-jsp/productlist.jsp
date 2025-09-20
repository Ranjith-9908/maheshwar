<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List"%>
<%@ page import="com.ranjith.beans.Product"%>

<%
List<Product> products = (List<Product>) request.getAttribute("products");
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Products</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css-file/productlist.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>
	<!-- Header -->
	<header class="header">
		<div class="logo">Maheshwar Store</div>
		<div class="welcome">Available Products</div>
		<nav class="nav-links">
		<a href="HomeServlet"><i class="fas fa-home"></i> Home</a> 
			<a href="CartServlet"><i class="fas fa-shopping-cart"></i> Cart</a>
			<a href="MyOrdersServlet.jsp"><i class="fas fa-shopping-cart"></i>
				Myorders</a> 
			 <a href="Logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
		</nav>
	</header>

	<!-- Main Content -->
	<main class="main-container">
		<h3>Browse Products</h3>

		<div class="product-grid">
			<%
			if (products != null && !products.isEmpty()) {
				for (Product p : products) {
			%>
			<div class="product-card">
				<img src="<%=p.getImageUrl()%>" alt="<%=p.getName()%>">
				<h4><%=p.getName()%></h4>
				<p class="price">
					₹
					<%=p.getPrice()%></p>
				<p class="desc"><%=p.getDescription()%></p>

				<form action="AddToCartServlet" method="post">
					<input type="hidden" name="productId" value="<%=p.getProductId()%>">
					<input type="number" name="quantity" value="1" min="1"
						max="<%=p.getStockQuantity()%>" required>
					<button type="submit" class="btn btn-primary">
						<i class="fas fa-cart-plus"></i> Add to Cart
					</button>
				</form>

			</div>
			<%
			}
			} else {
			%>
			<p>No products found in this category.</p>
			<%
			}
			%>
		</div>
	</main>
</body>
</html>
