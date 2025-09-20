<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List"%>
<%@ page import="com.ranjith.beans.CartItem"%>
<%@ page import="java.math.BigDecimal"%>
<%
List<CartItem> cart = (List<CartItem>) session.getAttribute("cartItems");
BigDecimal total = BigDecimal.ZERO;

if (cart != null) {
    for (CartItem item : cart) {
        total = total.add(item.getPrice().multiply(new BigDecimal(item.getQuantity())));
    }
}
%>
<!DOCTYPE html>
<html>
<head>
    <title>Checkout</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css-file/checkout.css">
</head>
<body>
    <h2>Checkout</h2>

    <%
    if (cart != null && !cart.isEmpty()) {
    %>
    <h3>Total Amount: ₹<%= total %></h3>
    <form action="CheckoutServlet" method="post">
        <button type="submit">Place Order</button>
    </form>
    <%
    } else {
    %>
    <p>Your cart is empty. <a href="HomeServlet">Shop now</a></p>
    <%
    }
    %>
</body>
</html>
