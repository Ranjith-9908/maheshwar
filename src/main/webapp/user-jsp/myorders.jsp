<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List"%>
<%@ page import="java.math.BigDecimal"%>
<%@ page import="com.ranjith.beans.Order"%>
<%@ page import="com.ranjith.beans.CartItem"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>My Orders</title>
<link rel="stylesheet" href="${pageContext.request.contextPath}/css-file/order.css">
<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

    <!-- ✅ Header -->
    <div class="header">
        <div class="logo">Maheshwar Store</div>
      
        <div class="nav-links">
            <a href="HomeServlet"><i class="fas fa-home"></i> Home</a>
            <a href="Logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
        </div>
    </div>

    <main class="main-container">
        <h2>My Orders</h2>

        <%
        List<Order> orders = (List<Order>) request.getAttribute("orders");
        if (orders == null || orders.isEmpty()) {
        %>
            <p style="color:red; text-align:center;">No orders placed yet.</p>
        <%
        } else {
            for (Order order : orders) {
        %>
            <div class="order-card">
                <h4>
                    Order #<%=order.getOrderId()%> | 
                    Status: <%=order.getStatus()%> | 
                    Date: <%=order.getOrderDate()%>
                </h4>
                <table class="order-table">
                    <thead>
                        <tr>
                            <th>Product</th>
                            <th>Price (₹)</th>
                            <th>Qty</th>
                            <th>Total (₹)</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                        BigDecimal total = BigDecimal.ZERO;
                        for (CartItem item : order.getItems()) {
                            BigDecimal subtotal = item.getPrice().multiply(new BigDecimal(item.getQuantity()));
                            total = total.add(subtotal);
                        %>
                        <tr>
                            <td><%=item.getName()%></td>
                            <td><%=item.getPrice()%></td>
                            <td><%=item.getQuantity()%></td>
                            <td><%=subtotal%></td>
                        </tr>
                        <% } %>
                    </tbody>
                    <tfoot>
                        <tr>
                            <td colspan="3" style="text-align:right;"><b>Total:</b></td>
                            <td><b>₹ <%=total%></b></td>
                        </tr>
                    </tfoot>
                </table>

                <!-- ✅ Cancel Order Button (only if Pending) -->
                <% if ("Pending".equalsIgnoreCase(order.getStatus())) { %>
                    <form action="CancelOrderServlet" method="post" style="margin-top:10px;">
                        <input type="hidden" name="orderId" value="<%=order.getOrderId()%>">
                        <button type="submit" class="btn-cancel">Cancel Order</button>
                    </form>
                <% } %>
            </div>
        <%
            }
        }
        %>
    </main>
</body>
</html>
