<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ page import="java.util.List"%>
<%@ page import="com.ranjith.beans.CartItem"%>
<%@ page import="java.math.BigDecimal"%>
<%
String error = request.getParameter("error");
if ("addToCartFailed".equals(error)) {
%>
<p style="color: red; text-align: center;">Failed to add product to
	cart. Please try again.</p>
<%
}
%>

<%
List<CartItem> cart = (List<CartItem>) request.getAttribute("cartItems");
BigDecimal total = BigDecimal.ZERO;

if (cart != null) {
	for (CartItem item : cart) {
		total = total.add(item.getPrice().multiply(new BigDecimal(item.getQuantity())));
	}
}
%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Your Cart</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css-file/cart.css">
<link rel="stylesheet"
	href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.2/css/all.min.css">
</head>
<body>

	<header class="header">
		<h2>Your Shopping Cart</h2>
		<nav>
			<a href="HomeServlet"><i class="fas fa-home"></i> Home</a>
			<a href="MyOrdersServlet.jsp"><i class="fas fa-shopping-cart"></i>
				Myorders</a> 
				 <a href="Logout"><i class="fas fa-sign-out-alt"></i> Logout</a>
		</nav>
	</header>

	<main class="cart-container">
		<%
		if (cart != null && !cart.isEmpty()) {
		%>
		<table class="cart-table">
			<thead>
				<tr>
					<th>Image</th>
					<th>Product</th>
					<th>Price</th>
					<th>Quantity</th>
					<th>Subtotal</th>
					<th>Action</th>
				</tr>
			</thead>
			<tbody>
				<%
				for (CartItem item : cart) {
					BigDecimal subtotal = item.getPrice().multiply(new BigDecimal(item.getQuantity()));
				%>
				<tr>
					<td><img src="<%=item.getImageUrl()%>"
						alt="<%=item.getName()%>" class="cart-img"></td>
					<td><%=item.getName()%></td>
					<td>₹<%=item.getPrice()%></td>
					<td>
						<form action="UpdateCartServlet" method="post">
							<input type="hidden" name="cartId" value="<%=item.getCartId()%>">
							<input type="number" name="quantity"
								value="<%=item.getQuantity()%>" min="1"
								max="<%=item.getStockQuantity()%>">
							<button type="submit" class="btn-update">Update</button>
						</form>
					</td>
					<td>₹<%=subtotal%></td>
					<td>
						<form action="RemoveFromCartServlet" method="post">
							<input type="hidden" name="cartId" value="<%=item.getCartId()%>">
							<button type="submit" class="btn-remove">Remove</button>
						</form>
					</td>
				</tr>
				<%
				}
				%>
			</tbody>
		</table>

		<div class="cart-summary">
			<h3>
				Total: ₹<%=total%></h3>
			<form action="CartServlet" method="post">
				<input type="hidden" name="action" value="clear">
				<button type="submit" class="btn-clear">Clear Cart</button>
			</form>
			 <form action="CheckoutServlet" method="post" style="display:inline-block;">
        <button type="submit" class="btn-checkout">Proceed to Checkout</button>
    </form>
		</div>

		<%
		} else {
		%>
		<p style="text-align: center;">Your cart is empty.</p>
		<%
		}
		%>
	</main>

</body>
</html>