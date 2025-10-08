<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Currency Converter Result</title>
    <link rel="stylesheet" href="styles.css" />
</head>
<body>
    <h2>Conversion Result</h2>
    <p>
        <%= request.getAttribute("amount") %> 
        <%= request.getAttribute("from") %> = 
        <%= request.getAttribute("converted") %> 
        <%= request.getAttribute("to") %>
    </p>
    <a href="index.jsp">Convert Again</a>
</body>
</html>
 
