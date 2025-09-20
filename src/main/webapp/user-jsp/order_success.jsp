<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List"%>
<%@ page import="com.ranjith.beans.CartItem"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Order Success</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css-file/order.css">
</head>
<body>

	<!-- ✅ Header -->
	<div class="header">
		<div class="logo">Maheshwar Store</div>
		<div class="welcome">Thank you for your order </div>
		<div class="nav-links">
			<a href="HomeServlet"><i class="fas fa-shopping-cart"></i> Home</a> <a
				href="Logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
		</div>
	</div>

	<!-- ✅ Success message -->
	<div class="main-container">
		<h3>Order Placed Successfully</h3>
		<p>Your payment has been received. Here are your order details:</p>

		<%
		// Get order details from request
		Integer orderId = (Integer) request.getAttribute("orderId");
		List<CartItem> orderItems = (List<CartItem>) request.getAttribute("orderItems");
		java.math.BigDecimal total = (java.math.BigDecimal) request.getAttribute("total");
		%>

		<!-- ✅ Order ID -->
		<p>
			<strong>Order ID:</strong> #<%=orderId%></p>

		<!-- ✅ Order Details Table -->
		<table class="order-table">
			<thead>
				<tr>
					<th>Product</th>
					<th>Price (₹)</th>
					<th>Quantity</th>
					<th>Total (₹)</th>
				</tr>
			</thead>
			<tbody>
				<%
				if (orderItems != null && !orderItems.isEmpty()) {
					for (CartItem item : orderItems) {
				%>
				<tr>
					<td><%=item.getName()%></td>
					<td><%=item.getPrice()%></td>
					<td><%=item.getQuantity()%></td>
					<td><%=item.getPrice().multiply(new java.math.BigDecimal(item.getQuantity()))%></td>
				</tr>
				<%
				}
				} else {
				%>
				<tr>
					<td colspan="4">No items found in your order.</td>
				</tr>
				<%
				}
				%>
			</tbody>
			<tfoot>
				<tr>
					<td colspan="3" style="text-align: right;"><strong>Grand
							Total:</strong></td>
					<td><strong>₹ <%=total%></strong></td>
				</tr>
			</tfoot>
		</table>

		<!-- ✅ Button -->
		<div style="margin-top: 20px;">
			<a href="user-jsp/userhome.jsp">
				<button class="btn-add">Continue Shopping</button>
			</a>
		</div>
	</div>

</body>
</html>
