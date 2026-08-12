<!DOCTYPE html>
<html>
<head>
    <title>Login Page</title>
</head>

<body>

<%
    String msg = (String) request.getAttribute("message");

    if (msg != null) {
        out.println(msg);
    }
%>

<br>

<h2>Login Form</h2>

<form action="/login" method="post">

    <table>

        <tr>
            <td>Username</td>
            <td>
                <input type="text" name="username">
            </td>
        </tr>

        <tr>
            <td>Password</td>
            <td>
                <input type="password" name="password">
            </td>
        </tr>

        <tr>
            <td></td>
            <td>
                <input type="submit" value="Login">
            </td>
        </tr>

    </table>

</form>

</body>
</html>