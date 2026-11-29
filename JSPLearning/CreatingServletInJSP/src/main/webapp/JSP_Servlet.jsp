<%@ page isELIgnored="false" %>
<html>
<body>

    <h1>This is the Registration Success Page JSP</h1>
    <%@
        page import="java.util.Date"
    %>
    <%!
        Date date=new Date();
    %>

    <%
        String name=request.getParameter("userName");
        String email=request.getParameter("userEmail");
        String city=request.getParameter("userCity");

    %>

    <h2>Hello <%= name %> !</h2>
    <h2>Your register email : <%=email%> and city : <%=city%> </h2>
</body>
</html>