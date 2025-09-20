<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="com.ranjith.beans.Product"%>
<%
    Product product = (Product) request.getAttribute("product");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Product</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css-file/adminhome.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css-file/forms.css">
    <link rel="stylesheet"
          href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>
<div class="dashboard-container">
    <!-- Sidebar -->
    <aside class="sidebar">
        <div class="sidebar-header">
            <h3>Admin Panel</h3>
        </div>
        <nav class="sidebar-nav">
            <a href="${pageContext.request.contextPath}/adminhome.jsp" class="nav-link"><i class="fas fa-tachometer-alt"></i> Dashboard</a>
            <a href="${pageContext.request.contextPath}/admin-jsp/manage-products.jsp" class="nav-link active"><i class="fas fa-box-open"></i> Manage Products</a>
            <a href="${pageContext.request.contextPath}/admin-jsp/manage-categories.jsp" class="nav-link"><i class="fas fa-tags"></i> Manage Categories</a>
            <a href="${pageContext.request.contextPath}/admin-jsp/view-orders.jsp" class="nav-link"><i class="fas fa-shopping-cart"></i> View Orders</a>
            <a href="${pageContext.request.contextPath}/admin-jsp/manage-users.jsp" class="nav-link"><i class="fas fa-users"></i> Manage Users</a>
        </nav>
        <div class="sidebar-footer">
            <a href="${pageContext.request.contextPath}/Logout" class="nav-link logout-link"><i class="fas fa-sign-out-alt"></i> Logout</a>
        </div>
    </aside>

    <!-- Main Content -->
    <main class="main-content">
        <header class="main-header">
            <h2><i class="fas fa-edit"></i> Edit Product</h2>
        </header>

        <div class="card form-card">
            <form action="${pageContext.request.contextPath}/UpdateProductServlet" method="post" class="styled-form">
                <input type="hidden" name="productId" value="<%= product.getProductId() %>">

                <div class="form-group">
                    <label>Product Name</label>
                    <input type="text" name="name" value="<%= product.getName() %>" required>
                </div>

                <div class="form-group">
                    <label>Description</label>
                    <textarea name="description" rows="3" required><%= product.getDescription() %></textarea>
                </div>

                <div class="form-group">
                    <label>Price (₹)</label>
                    <input type="number" step="0.01" name="price" value="<%= product.getPrice() %>" required>
                </div>

                <div class="form-group">
                    <label>Size (inch)</label>
                    <input type="text" name="size" value="<%= product.getSize() %>">
                </div>

                <div class="form-group">
                    <label>Thickness (mm)</label>
                    <input type="text" name="thickness" value="<%= product.getThickness() %>">
                </div>

                <div class="form-group">
                    <label>Colour</label>
                    <input type="text" name="colour" value="<%= product.getColour() %>">
                </div>

                <div class="form-group">
                    <label>Stock Quantity</label>
                    <input type="number" name="stockQuantity" value="<%= product.getStockQuantity() %>" required>
                </div>

                <div class="form-group">
                    <label>Category ID</label>
                    <input type="number" name="categoryId" value="<%= product.getCategoryId() %>" required>
                </div>

                <button type="submit" class="btn btn-primary">
                    <i class="fas fa-save"></i> Save Changes
                </button>
                <a href="${pageContext.request.contextPath}/admin-jsp/manage-products.jsp" class="btn btn-cancel">
                    <i class="fas fa-times"></i> Cancel
                </a>
            </form>
        </div>
    </main>
</div>
</body>
</html>
