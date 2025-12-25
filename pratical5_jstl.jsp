<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    String user = "Kuntal";
%>
<html>
<body>

<h2>Hello using Scriptlet: <%= user %></h2>

<c:set var="fruits" value="${['Apple','Banana','Cherry']}"/>
<h3>Fruits List:</h3>
<ul>
    <c:forEach var="fruit" items="${fruits}">
        <li>${fruit}</li>
    </c:forEach>
</ul>

<p>Request Method: <%= request.getMethod() %></p>
<p>Client IP: <%= request.getRemoteAddr() %></p>

</body>
</html>
