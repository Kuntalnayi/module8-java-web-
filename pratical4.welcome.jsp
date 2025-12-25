<%
    String username = (String) session.getAttribute("username");
    if(username == null){
        response.sendRedirect("login.jsp");
    }
%>
<html>
<body>
<h2>Welcome, <%= username %></h2>
</body>
</html>
