<%-- 
    Document   : product
    Created on : 2 Mar 2026, 5:08:31 pm
    Author     : tejan
--%>

<%@page import="ejb.CategoryBeanLocal"%>
<%@page import="java.util.List"%>
<%@page import="ejb.ProductBeanLocal"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="javax.naming.Context"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Product</title>
    </head>
    <body>
        <h1>Product</h1>
        
        <%
            // EJB Lookup
            Context ctx = new InitialContext();
            ProductBeanLocal bean = (ProductBeanLocal) ctx.lookup("java:module/ProductBean");
            CategoryBeanLocal categoryBean = (CategoryBeanLocal) ctx.lookup("java:module/CategoryBean");

            
            List<String[]> products = bean.getAllProducts();

            List<String[]> categories = categoryBean.getAllCategories();

            // Edit mode check
            String editId = request.getParameter("editId");

            String name = "";
            String price = "";
            String stock = "";
            String categoryId = "";

            if (editId != null) {
                for (String[] row : products) {
                    if (row[0].equals(editId)) {
                        name = row[1];
                        price = row[2];
                        stock = row[3];
                        categoryId = row[4];
                        break;
                    }
                }
            }
        %>
    
        
        <form action="ProductServlet" method="post">
            <input type="hidden" name="action" value="<%= (editId != null) ? "update" : "add" %>">

            <% if (editId != null) { %>
                <input type="hidden" name="id" value="<%= editId %>">
            <% } %>

            Name:
            <input type="text" name="name" value="<%= name %>" required><br><br>

            Price:
            <input type="text" name="price" value="<%= price %>" required><br><br>

            Stock:
            <input type="text" name="stock" value="<%= stock %>" required><br><br>

            Category:
            <select name="categoryId" required>
                <option value="">-- Select Category --</option>
                <%
                    for(String[] cat : categories){
                        String selected = "";
                        if(cat[0].equals(categoryId)){
                            selected = "selected";
                        }
                %>
                    <option value="<%= cat[0] %>" <%= selected %>>
                        <%= cat[1] %>
                    </option>
                <%
                    }
                %>
            </select>
            <br><br>


            <input type="submit" value="<%= (editId != null) ? "Update Product" : "Add Product" %>">

            <% if (editId != null) { %>
                <a href="product.jsp">Cancel</a>
            <% } %>
        </form>

        <hr>

        <table border="1" cellpadding="5">
            <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Price</th>
            <th>Stock</th>
            <th>Category</th>
            <th>Edit</th>
            <th>Delete</th>
            </tr>

            <%
            for(String[] row : products){
            %>
                <tr>
                    <td><%= row[0] %></td>
                    <td><%= row[1] %></td>
                    <td><%= row[2] %></td>
                    <td><%= row[3] %></td>
                    <td><%= row[4] %></td>
                    <!-- EDIT -->
                    <td>
                        <a href="product.jsp?editId=<%= row[0] %>">Edit</a>
                    </td>

                    <!-- DELETE -->
                    <td>
                        <form action="ProductServlet" method="post">
                            <input type="hidden" name="action" value="delete">
                            <input type="hidden" name="id" value="<%= row[0] %>">
                            <input type="submit" value="Delete">
                        </form>
                    </td>
                </tr>
            <%
            }
            %>
        </table>
    </body>
</html>
