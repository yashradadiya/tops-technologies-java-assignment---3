<%@ page session="true" %>
<%
    String user = (String) session.getAttribute("user");
%>
<html><body>
<% if (user == null) { %>
<p>No user in session. Register via <a href="RegistrationForm.jsp">form</a>.</p>
<% } else { %>
<p>Logged in as <b><%= user %></b></p>
<% } %>
</body></html>
