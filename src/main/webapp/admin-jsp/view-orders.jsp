<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List, java.math.BigDecimal"%>
<%@ page import="com.ranjith.beans.Order"%>
<%@ page import="com.ranjith.beans.CartItem"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Admin - View Orders</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css-file/admin-orders.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>
	<div class="admin-container">
		<h2>All Customer Orders</h2>

		<%
		List<Order> orders = (List<Order>) request.getAttribute("orders");
		if (orders == null || orders.isEmpty()) {
		%>
		<p style="color: red;">No orders available.</p>
		<%
		} else {
		for (Order order : orders) {
		%>
		<div class="order-card">
			<h4>
				Order #<%=order.getOrderId()%>
				| User ID:
				<%=order.getUserId()%>
				| Status:
				<%=order.getStatus()%>
				| Date:
				<%=order.getOrderDate()%>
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
					if (order.getItems() != null) {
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
					<%
					}
					}
					%>
				</tbody>
				<tfoot>
					<tr>
						<td colspan="3" style="text-align: right;"><b>Total:</b></td>
						<td><b>₹ <%=total%></b></td>
					</tr>
				</tfoot>
			</table>

			<!-- ✅ Change Status -->
			<form action="AdminUpdateOrderServlet" method="post"
				style="margin-top: 10px;">
				<input type="hidden" name="orderId" value="<%=order.getOrderId()%>">
				<select name="status">
					<option value="Pending"
						<%="Pending".equals(order.getStatus()) ? "selected" : ""%>>Pending</option>
					<option value="Processing"
						<%="Processing".equals(order.getStatus()) ? "selected" : ""%>>Processing</option>
					<option value="Shipped"
						<%="Shipped".equals(order.getStatus()) ? "selected" : ""%>>Shipped</option>
					<option value="Delivered"
						<%="Delivered".equals(order.getStatus()) ? "selected" : ""%>>Delivered</option>
					<option value="Cancelled"
						<%="Cancelled".equals(order.getStatus()) ? "selected" : ""%>>Cancelled</option>
				</select>
				<button type="submit" class="btn-update">Update</button>
			</form>
		</div>
		<%
		}
		}
		%>
	</div>
</body>
</html>
