<%@ page import="java.util.List" %>
<%@ page import="com.inventory.model.InventoryForm" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<html>
<head>
<title>Inventory Search</title>
<style>
    body { font-family: Arial; background:#f5f5f5; padding:20px; }
    h2 { color:#337ab7; }
    form {
        background:#fff;
        padding:20px;
        border-radius:8px;
        margin-bottom:30px;
        display:flex;
        gap:15px;
        flex-wrap:wrap;
    }
    input, select {
        padding:8px;
        border-radius:4px;
        border:1px solid #ccc;
    }
    button {
        background:#337ab7;
        color:white;
        padding:10px 20px;
        border:none;
        border-radius:4px;
        cursor:pointer;
    }
    button:hover { background:#285e8e; }
    table {
        width:100%;
        border-collapse:collapse;
        background:#fff;
        box-shadow:0 2px 5px rgba(0,0,0,0.1);
    }
    th, td {
        padding:12px;
        border-bottom:1px solid #ddd;
    }
    th { background:#337ab7; color:white; }
    tr:hover { background:#f1f1f1; }
    .no-results {
        padding:15px;
        background:#fff;
        box-shadow:0 2px 5px rgba(0,0,0,0.1);
        color:#555;
        margin-top:20px;
    }
</style>
</head>

<body>
<h2>Inventory Search</h2>

<form method="get" action="search">
    <input type="text" name="q" placeholder="Product name">
    <select name="category">
        <option value="">All Categories</option>
        <option value="Electronics">Electronics</option>
        <option value="Furniture">Furniture</option>
        <option value="Stationery">Stationery</option>
    </select>
    <input type="text" name="minPrice" placeholder="Min Price">
    <input type="text" name="maxPrice" placeholder="Max Price">
    <button type="submit">Search</button>
</form>

<%
    List<InventoryForm> inventoryList =
        (List<InventoryForm>) request.getAttribute("inventoryList");
%>

<% if (inventoryList != null && !inventoryList.isEmpty()) { %>
<table>
    <tr>
        <th>ID</th>
        <th>Product</th>
        <th>Category</th>
        <th>Price</th>
    </tr>
    <% for (InventoryForm inv : inventoryList) { %>
    <tr>
        <td><%= inv.getId() %></td>
        <td><%= inv.getProductName() %></td>
        <td><%= inv.getCategory() %></td>
        <td>₹ <%= inv.getPrice() %></td>
    </tr>
    <% } %>
</table>
<% } else if (inventoryList != null) { %>
<div class="no-results">No results found.</div>
<% } %>

</body>
</html>
