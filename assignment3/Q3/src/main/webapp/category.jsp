<%-- 
    Document   : category
    Created on : 2 Mar 2026, 5:17:17 pm
    Author     : tejan
--%>

<%@page import="java.util.List"%>
<%@page import="ejb.CategoryBeanLocal"%>
<%@page import="javax.naming.InitialContext"%>
<%@page import="javax.naming.Context"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Category</title>
    </head>
    <body>
        <h1>Category</h1>
        
         <%
            Context ctx = new InitialContext();
            CategoryBeanLocal bean = (CategoryBeanLocal) ctx.lookup("java:module/CategoryBean");

            List<String[]> list = bean.getAllCategories();
            
             // Check if edit mode
            String editId = request.getParameter("editId");
            String editName = "";

            if (editId != null) {
                for (String[] row : list) {
                    if (row[0].equals(editId)) {
                        editName = row[1];
                        break;
                    }
                }
            }
        %>
        
        <form action="CategoryServlet" method="post">
            <input type="hidden" name="action" value="<%= (editId != null) ? "update" : "add" %>">
            <% if(editId != null) { %>
                <input type="hidden" name="id" value="<%= editId %>">
            <% } %>
            
            Category Name: 
            <input type="text" name="name" value="<%= editName %>" required>
            <input type="submit" value="<%= (editId != null) ? "Update" : "Add" %>">
            
            <% if (editId != null) { %>
                <a href="category.jsp">Cancel</a>
            <% } %>
        </form>

        <hr>

        <table border="1" cellpadding="5">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Edit</th>
                <th>Delete</th>
            </tr>

            <%
            for(String[] row : list){
            %>
                <tr>
                    <td><%= row[0] %></td>
                    <td><%= row[1] %></td>
                    <!-- EDIT BUTTON -->
                    <td>
                        <a href="category.jsp?editId=<%= row[0] %>">Edit</a>
                    </td>

                    <!-- DELETE BUTTON -->
                    <td>
                        <form action="CategoryServlet" method="post">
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
