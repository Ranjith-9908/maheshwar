<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Admin Dashboard</title>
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
		<aside class="sidebar">
			<div class="sidebar-header">
				<h3>Admin Panel</h3>
			</div>
			<nav class="sidebar-nav">
				<a href="#" class="nav-link active"><i
					class="fas fa-tachometer-alt"></i> Dashboard</a> <a
					href="admin-jsp/manage-products.jsp" class="nav-link"><i
					class="fas fa-box-open"></i> Manage Products</a> <a
					href="admin-jsp/manage-categories.jsp" class="nav-link"><i
					class="fas fa-tags"></i> Manage Categories</a> <a
					href="AdminViewOrdersServlet" class="nav-link"><i
					class="fas fa-shopping-cart"></i> View Orders</a>
					<!--  <a href="AdminViewUsersServlet" class="nav-link"><i
					class="fas fa-users"></i> Manage Users</a> -->
			</nav>
			<div class="sidebar-footer">
				<a href="Logout" class="nav-link logout-link"><i
					class="fas fa-sign-out-alt"></i> Logout</a>
			</div>
		</aside>

		<main class="main-content">
			<header class="main-header">
				<h2>Welcome, Admin ${currentUser.firstName}!</h2>
			</header>

			<div class="dashboard-cards">
				<div class="card">
					<div class="card-icon">
						<i class="fas fa-box-open"></i>
					</div>
					<div class="card-body">
						<h4>Manage Products</h4>
						<p>Add, edit, or remove products from your store.</p>
						<a href="admin-jsp/manage-products.jsp" class="card-link">Go
							to Products &rarr;</a>
					</div>
				</div>

				<div class="card">
					<div class="card-icon">
						<i class="fas fa-tags"></i>
					</div>
					<div class="card-body">
						<h4>Manage Categories</h4>
						<p>Organize products by creating and editing categories.</p>
						<a href="admin-jsp/manage-categories.jsp" class="card-link">Go
							to Categories &rarr;</a>
					</div>
				</div>

				<div class="card">
					<div class="card-icon">
						<i class="fas fa-shopping-cart"></i>
					</div>
					<div class="card-body">
						<h4>View Orders</h4>
						<p>Track new, processing, and completed customer orders.</p>
						<a href="AdminViewOrdersServlet" class="card-link">Go to
							Orders &rarr;</a>
					</div>
				</div>
			</div>
		</main>
	</div>
</body>
</html>