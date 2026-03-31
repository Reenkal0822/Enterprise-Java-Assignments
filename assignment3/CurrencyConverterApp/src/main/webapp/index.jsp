<%-- 
    Document   : index
    Created on : 26-Feb-2026, 11:07:23 am
    Author     : root
--%>

<%@page import="java.util.*"%>
<%@page import="Entity.CurrencyRate"%>
<%@page import="ejb.CurrencyConverterRemoteLocal"%>
<%@page import="jakarta.ejb.EJB"%>

<%
    // Lookup EJB manually
    CurrencyConverterRemoteLocal crl =
        (CurrencyConverterRemoteLocal) new javax.naming.InitialContext()
        .lookup("java:module/CurrencyConverterRemote");

    Collection<CurrencyRate> list = crl.getcurrencydata();

    Set<String> fromSet = new HashSet<>();
    Set<String> toSet = new HashSet<>();

    for (CurrencyRate c : list) {
        fromSet.add(c.getFromCurrency());
        toSet.add(c.getToCurrency());
    }
%>

<!DOCTYPE html>
<html>
<body>

<h2>Currency Converter</h2>

<form action="CurrencyServlet" method="post">

    Amount:
    <input type="text" name="amount"><br><br>

    From:
    <select name="from">
        <% for(String f : fromSet){ %>
            <option value="<%= f %>"><%= f %></option>
        <% } %>
    </select>
    <br><br>

    To:
    <select name="to">
        <% for(String t : toSet){ %>
            <option value="<%= t %>"><%= t %></option>
        <% } %>
    </select>
    <br><br>

    <input type="submit" value="Convert">

</form>

</body>
</html>