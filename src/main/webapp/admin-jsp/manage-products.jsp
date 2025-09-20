<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List"%>
<%@ page import="com.ranjith.beans.Product"%>
<%@ page import="com.ranjith.DAOimpl.ProductDAOimpl"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Manage Products</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css-file/adminhome.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap"
	rel="stylesheet">
</head>
<body>
	<div class="dashboard-container">
		<!-- Sidebar -->
		<aside class="sidebar">
			<div class="sidebar-header">
				<h3>Admin Panel</h3>
			</div>
			<nav class="sidebar-nav">
				<a href="${pageContext.request.contextPath}/adminhome.jsp"
					class="nav-link"><i class="fas fa-tachometer-alt"></i>
					Dashboard</a> <a
					href="${pageContext.request.contextPath}/admin-jsp/manage-products.jsp"
					class="nav-link active"><i class="fas fa-box-open"></i> Manage
					Products</a> <a
					href="${pageContext.request.contextPath}/admin-jsp/manage-categories.jsp"
					class="nav-link"><i class="fas fa-tags"></i> Manage Categories</a>
				<a
					href="${pageContext.request.contextPath}/admin-jsp/view-orders.jsp"
					class="nav-link"><i class="fas fa-shopping-cart"></i> View
					Orders</a> <a
					href="${pageContext.request.contextPath}/admin-jsp/manage-users.jsp"
					class="nav-link"><i class="fas fa-users"></i> Manage Users</a>
			</nav>
			<div class="sidebar-footer">
				<a href="${pageContext.request.contextPath}/Logout"
					class="nav-link logout-link"><i class="fas fa-sign-out-alt"></i>
					Logout</a>
			</div>
		</aside>

		<!-- Main Content -->
		<main class="main-content">
			<header class="main-header">
				<h2>Manage Products</h2>
			</header>

			<!-- Add Product Form -->
			<div class="card form-card">
				<h4>Add New Product</h4>

				<style>
.basic-form {
	max-width: 500px;
	margin: 20px auto;
	padding: 15px;
	border: 1px solid #ddd;
	border-radius: 8px;
	background: #fff;
	font-family: Arial, sans-serif;
}

.basic-form h2 {
	text-align: center;
	margin-bottom: 15px;
}

.basic-form .form-group {
	margin-bottom: 12px;
}

.basic-form label {
	display: block;
	margin-bottom: 5px;
	font-weight: bold;
	font-size: 14px;
}

.basic-form input, .basic-form button {
	width: 100%;
	padding: 8px;
	font-size: 14px;
	border: 1px solid #ccc;
	border-radius: 5px;
}

.basic-form button {
	background: #4a90e2;
	color: #fff;
	font-weight: bold;
	cursor: pointer;
	border: none;
}

.basic-form button:hover {
	background: #357abd;
}
</style>

				<div class="basic-form">
					<h2>Add New Product</h2>
					<form action="${pageContext.request.contextPath}/AddProductServlet"
						method="post" enctype="multipart/form-data">
						<input type="hidden" name="action" value="add">

						<div class="form-group">
							<label>Product Name</label> <input type="text" name="name"
								required>
						</div>

						<div class="form-group">
							<label>Description</label> <input type="text" name="description"
								required>
						</div>
						<div class="form-group" style="position: relative;">
							<label>Price</label> <span
								style="position: absolute; left: 10px; top: 35px; font-size: 16px;">₹</span>
							<input type="number" step="0.01" name="price" required
								style="padding-left: 25px; width: 150px;">
						</div>


						<div class="form-group">
							<label>Size</label> <input type="text" name="size">
						</div>

						<div class="form-group">
							<label>Thickness</label> <input type="text" name="thickness">
						</div>

						<div class="form-group">
							<label>Colour</label> <input type="text" name="colour">
						</div>

						<div class="form-group">
							<label>Stock Quantity</label> <input type="number"
								name="stockQuantity" required>
						</div>

						<div class="form-group">
							<label>Upload Image</label> <input type="file" name="imageurl"
								accept="image/*" required>
						</div>

						<div class="form-group">
							<label>Category ID</label> <input type="number" name="categoryId"
								required>
						</div>

						<button type="submit">+ Add Product</button>
					</form>
				</div>




			</div>

			<!-- Product List Table -->
			<div class="card">
				<h4>All Products</h4>
				<table class="content-table">
					<thead>
						<tr>
							<th>ID</th>
							<th>Name</th>
							<th>Price</th>
							<th>Colour</th>
							<th>Size(inch)</th>
							<th>Thickness(mm)</th>
							<th>Stock</th>

							<th style="width: 350px;">Actions</th>
						</tr>
					</thead>
					<tbody>
						<%
						ProductDAOimpl productDAO = new ProductDAOimpl();
						List<Product> products = productDAO.getAllProducts();
						if (products != null && !products.isEmpty()) {
							for (Product p : products) {
						%>
						<tr>
							<td><%=p.getProductId()%></td>
							<td><%=p.getName()%></td>
							<td>₹<%=p.getPrice()%></td>
							<td><%=p.getColour()%></td>
							<td><%=p.getSize()%></td>
							<td><%=p.getThickness()%></td>
							<td><%=p.getStockQuantity()%></td>


							<td>
								<div class="action-forms">
									<!-- Update Product -->
									<form
										action="${pageContext.request.contextPath}/EditProductServlet"
										method="get">
										<input type="hidden" name="productId"
											value="<%=p.getProductId()%>">
										<button type="submit" class="btn btn-update">
											<i class="fas fa-edit"></i> Edit
										</button>
									</form>

									<form
										action="${pageContext.request.contextPath}/DeleteProductServlet"
										method="post">
										<input type="hidden" name="action" value="delete"> <input
											type="hidden" name="productId" value="<%=p.getProductId()%>">
										<button type="submit" class="btn btn-delete"
											onclick="return confirm('Are you sure you want to delete this product?')">
											<i class="fas fa-trash"></i> Delete
										</button>
									</form>
								</div>
							</td>
						</tr>
						<%
						}
						} else {
						%>
						<tr>
							<td colspan="5" style="text-align: center;">No products
								found.</td>
						</tr>
						<%
						}
						%>
					</tbody>
				</table>
			</div>
		</main>
	</div>
</body>
</html>
