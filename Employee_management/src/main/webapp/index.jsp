<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Employee Management System - Login</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body class="bg-light">
<div class="container">
    <div class="row justify-content-center mt-5">
        <div class="col-md-5">
            <div class="card shadow">
                <div class="card-body">
                    <h4 class="card-title mb-3">Employee Management System</h4>
                    <form method="post" action="${pageContext.request.contextPath}/login">
                        <div class="mb-3">
                            <label>Email</label>
                            <input class="form-control" type="email" name="email" required/>
                        </div>
                        <div class="mb-3">
                            <label>Password</label>
                            <input class="form-control" type="password" name="password" required/>
                        </div>
                        <button class="btn btn-primary w-100">Login</button>
                    </form>
                    <c:if test="${not empty error}">
                        <div class="alert alert-danger mt-3">${error}</div>
                    </c:if>
                    <hr/>
                    <div>
                        <strong>Test accounts:</strong>
                        <ul>
                            <li>Manager: alice.manager@company.com / password123</li>
                            <li>Employee: bob.employee@company.com / password123</li>
                        </ul>
                    </div>
                </div>
            </div>
            <p class="text-center text-muted mt-3">Built with Java, JSP, Servlets, JDBC, MySQL</p>
        </div>
    </div>
</div>
</body>
</html>
