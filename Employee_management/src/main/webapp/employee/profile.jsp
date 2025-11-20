<%@ page contentType="text/html;charset=UTF-8" %>
<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<jsp:include page="/common/header.jsp" />
<div class="container mt-4">
    <div class="row">
        <div class="col-md-3">
            <jsp:include page="/common/navbar.jsp" />
        </div>
        <div class="col-md-9">
            <h3>Your Profile</h3>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            <form method="post" action="${pageContext.request.contextPath}/employee/profile/update">
                <div class="mb-3">
                    <label>Name</label>
                    <input class="form-control" name="name" value="${user.name}" required/>
                </div>
                <div class="mb-3">
                    <label>Email</label>
                    <input class="form-control" name="email" value="${user.email}" required/>
                </div>
                <div class="mb-3">
                    <label>Age</label>
                    <input class="form-control" name="age" value="${user.age}"/>
                </div>
                <div class="mb-3">
                    <label>Avatar URL</label>
                    <input class="form-control" name="avatar" value="${user.avatar}"/>
                </div>
                <button class="btn btn-primary">Update</button>
            </form>
        </div>
    </div>
</div>
<jsp:include page="/common/footer.jsp" />
</body>
</html>
