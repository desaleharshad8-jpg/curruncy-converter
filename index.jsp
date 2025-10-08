<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Currency Converter</title>
    <link rel="stylesheet" href="styles.css" />
</head>
<body>
    <h2>Currency Converter</h2>
    <form action="convert" method="post">
        Amount: <input type="number" name="amount" step="0.01" required /><br/>
        From: 
        <select name="from_currency">
            <option value="USD">USD</option>
            <option value="INR">INR</option>
            <option value="EUR">EUR</option>
        </select>
        To: 
        <select name="to_currency">
            <option value="USD">USD</option>
            <option value="INR">INR</option>
            <option value="EUR">EUR</option>
        </select>
        <br/>
        <input type="submit" value="Convert" />
    </form>
</body>
</html>
 
