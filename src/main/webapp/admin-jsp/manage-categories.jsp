<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List"%>
<%@ page import="com.ranjith.beans.Category"%>
<%@ page import="com.ranjith.DAOimpl.CategoryDAOimpl"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Manage Categories</title>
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
					class="nav-link"><i class="fas fa-box-open"></i> Manage
					Products</a> <a
					href="${pageContext.request.contextPath}/admin-jsp/manage-categories.jsp"
					class="nav-link active"><i class="fas fa-tags"></i> Manage
					Categories</a> <a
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
				<h2>Manage Categories</h2>
			</header>

			<!-- Add Form -->
			<div class="card form-card">
				<h4>Add New Category</h4>
				<form action="${pageContext.request.contextPath}/CategoryServlet"
					method="post" class="add-form" enctype="multipart/form-data">
					<input type="hidden" name="action" value="add"> <input
						type="text" name="categoryName"
						placeholder="Enter new category name" required> <label>Upload
						Image:</label> <input type="file" name="imageUrl" accept="image/*"
						required>
					<button type="submit" class="btn btn-primary">
						<i class="fas fa-plus"></i> Add Category
					</button>
				</form>
			</div>

			<!-- Success / Error Message -->
			<%
			String msg = (String) request.getAttribute("message");
			if (msg != null) {
			%>
			<div
				style="padding:10px; margin-bottom:15px; border-radius:5px;
                            background-color:<%=msg.startsWith("❌") ? "#ffcccc" : "#ccffcc"%>;
                            color:<%=msg.startsWith("❌") ? "red" : "green"%>; font-weight:bold;">
				<%=msg%>
			</div>
			<%
			}
			%>

			<!-- Category Table -->
			<div class="card">
				<h4>All Categories</h4>
				<table class="content-table">
					<thead>
						<tr>
							<th>ID</th>
							<th>Image</th>
							<th>Category Name</th>
							<th style="width: 300px;">Actions</th>
						</tr>
					</thead>
					<tbody>
						<%
						CategoryDAOimpl categoryDAO = new CategoryDAOimpl();
						List<Category> categories = categoryDAO.getAllCategories();
						if (categories != null && !categories.isEmpty()) {
							for (Category cat : categories) {
						%>
						<tr>
							<td><%=cat.getCategoryId()%></td>
							<td>
								<%
								if (cat.getImageUrl() != null && !cat.getImageUrl().isEmpty()) {
								%>
								<img src="<%=cat.getImageUrl()%>" alt="Category Image"
								style="width: 80px; height: 80px; object-fit: cover; border-radius: 5px;">
								<%
								} else {
								%> <span>No Image</span> <%
 }
 %>
							</td>
							<td><%=cat.getCategoryName()%></td>
							<td>
								<div class="action-forms">
									<!-- Update Form -->
									<form
										action="${pageContext.request.contextPath}/CategoryServlet"
										method="post" enctype="multipart/form-data">
										<%-- ✅ Add enctype here --%>
										<input type="hidden" name="action" value="update"> <input
											type="hidden" name="categoryId"
											value="<%=cat.getCategoryId()%>"> <input
											type="text" name="categoryName"
											value="<%=cat.getCategoryName()%>" required>

										<!-- Upload New Image -->
										<input type="file" name="image" accept="image/*">

										<button type="submit" class="btn btn-update">
											<i class="fas fa-save"></i> Update
										</button>
									</form>


									<!-- Delete Form -->
									<form
										action="${pageContext.request.contextPath}/CategoryServlet"
										method="post" style="display: inline-block;">
										<input type="hidden" name="action" value="delete"> <input
											type="hidden" name="categoryId"
											value="<%=cat.getCategoryId()%>">
										<button type="submit" class="btn btn-delete"
											onclick="return confirm('Are you sure you want to delete this category?')">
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
							<td colspan="4" style="text-align: center;">No categories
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
