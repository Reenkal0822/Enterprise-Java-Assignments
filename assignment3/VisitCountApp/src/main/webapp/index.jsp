<%-- 
    Document   : index
    Created on : 26-Feb-2026, 12:00:48 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
   <head>
        <title>Page Visit Tracker</title>
    </head>
    <body>
        <h2>Welcome to My Page</h2>

        <p>Your IP Address: ${ip}</p>
        <p>Number of Visits: ${count}</p>

        <a href="VisitServlet">Refresh Page / Visit Again</a>
    </body>
</html>
