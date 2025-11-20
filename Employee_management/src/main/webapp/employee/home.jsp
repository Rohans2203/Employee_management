<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<%-- Session check --%>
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
    <title>Employee Home</title>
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
            <h3>Welcome, ${sessionScope.name}</h3>
            <hr/>
            <div class="row">
                <div class="col-sm-4">
                    <div class="card p-3">
                        <h5>Timesheets</h5>
                        <p>${fn:length(timesheets)} entries</p>
                        <a href="${pageContext.request.contextPath}/employee/timesheets" class="btn btn-outline-primary btn-sm">View</a>
                    </div>
                </div>
                <div class="col-sm-4">
                    <div class="card p-3">
                        <h5>Leaves</h5>
                        <p>${fn:length(leaves)} requests</p>
                        <a href="${pageContext.request.contextPath}/employee/leaves" class="btn btn-outline-primary btn-sm">View</a>
                    </div>
                </div>
                <div class="col-sm-4">
                    <div class="card p-3">
                        <h5>Profile</h5>
                        <p>${user.name}</p>
                        <a href="${pageContext.request.contextPath}/employee/profile" class="btn btn-outline-primary btn-sm">Edit</a>
                    </div>
                </div>
            </div>

            <h4 class="mt-4">Recent Timesheets</h4>
            <table class="table table-sm">
                <thead><tr><th>Date</th><th>Hours</th><th>Status</th></tr></thead>
                <tbody>
                <c:forEach var="t" items="${timesheets}">
                    <tr>
                        <td>${t.date}</td>
                        <td>${t.totalHours}</td>
                        <td>${t.status}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>

            <h4 class="mt-4">Recent Leaves</h4>
            <table class="table table-sm">
                <thead><tr><th>From</th><th>To</th><th>Status</th></tr></thead>
                <tbody>
                <c:forEach var="l" items="${leaves}">
                    <tr>
                        <td>${l.fromDate}</td>
                        <td>${l.toDate}</td>
                        <td>${l.status}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>

        </div>
    </div>
</div>
<jsp:include page="/common/footer.jsp" />
</body>
</html>
