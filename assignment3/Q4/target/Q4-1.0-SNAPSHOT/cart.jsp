<%-- 
    Document   : cart
    Created on : 2 Mar 2026, 6:35:00 pm
    Author     : tejan
--%>

<%@page import="ejb.BookBeanLocal"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
        <h2>Available Books</h2>
       
        <%
          List<String[]> books = new ejb.BookBean().getAllBooks();
        %>

        <table border="1">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Author</th>
                <th>Price</th>
                <th>Add</th>
            </tr>

            <% for(String[] b : books){ %>
                <tr>
                    <td><%=b[0]%></td>
                    <td><%=b[1]%></td>
                    <td><%=b[2]%></td>
                    <td><%=b[3]%></td>
                    <td>
                        <form action="CartServlet" method="post">
                            <input type="hidden" name="action" value="add">
                            <input type="hidden" name="id" value="<%=b[0]%>">
                            <input type="submit" value="Add to Cart">
                        </form>
                    </td>
                </tr>
            <% } %>
        </table>

        <br>
        <form action="CartServlet" method="post">
            <input type="hidden" name="action" value="checkout">
            <input type="submit" value="Checkout">
        </form>
    </body>
</html>
