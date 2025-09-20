<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ranjith.beans.Product" %>

<%
    List<Product> products = (List<Product>) request.getAttribute("products");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Search Results</title>
    <%-- Make sure this path is correct for your project structure --%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css-file/search-results.css">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
    <header class="header">
        <div class="container">
            <h2>Search Results</h2>
            <nav>
                <a href="${pageContext.request.contextPath}/user-jsp/userhome.jsp"><i class="fas fa-home"></i> Home</a>
                <a href="${pageContext.request.contextPath}/cart.jsp"><i class="fas fa-shopping-cart"></i> Cart</a>
                <a href="${pageContext.request.contextPath}/Logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
            </nav>
        </div>
    </header>

    <main class="main-content">
        <div class="container">
            <h3>Products Found</h3>
            <div class="product-grid">
                <%
                    if (products != null && !products.isEmpty()) {
                        for (Product p : products) {
                %>
                    <div class="product-card">
                        <div class="product-image-container">
                            <%-- Use a default image if the URL is empty or null --%>
                            <img src="${not empty p.imageUrl ? p.imageUrl : pageContext.request.contextPath += '/path/to/default-image.png'}" 
                                 alt="<%=p.getName()%>" class="product-image">
                        </div>
                        <div class="product-info">
                            <h4 class="product-name"><%=p.getName()%></h4>
                            <p class="product-description"><%=p.getDescription()%></p>
                            <div class="product-price">₹<%= String.format("%.2f", p.getPrice()) %></div>
                        </div>
                        <form action="CartServlet" method="post" class="product-action">
                            <input type="hidden" name="productId" value="<%=p.getProductId()%>">
                            <button type="submit" class="add-to-cart-btn">
                                <i class="fas fa-cart-plus"></i> Add to Cart
                            </button>
                        </form>
                    </div>
                <%
                        }
                    } else {
                %>
                    <p class="no-results">No products found for your search.</p>
                <%
                    }
                %>
            </div>
        </div>
    </main>
</body>
</html>