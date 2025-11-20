<%@ page contentType="text/html;charset=UTF-8" %>
<%
    if (session.getAttribute("userId") == null || !"manager".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Employee Report</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<jsp:include page="/common/header.jsp" />
<div class="container mt-4">
    <div class="row">
        <div class="col-md-3"><jsp:include page="/common/navbar.jsp" /></div>
        <div class="col-md-9">
            <h3>Report for ${employee.name}</h3>
            <h5>Timesheets</h5>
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

            <h5 class="mt-4">Leaves</h5>
            <table class="table table-sm">
                <thead><tr><th>From</th><th>To</th><th>Reason</th><th>Status</th></tr></thead>
                <tbody>
                <c:forEach var="l" items="${leaves}">
                    <tr>
                        <td>${l.fromDate}</td>
                        <td>${l.toDate}</td>
                        <td>${l.reason}</td>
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
