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
    <title>Manager Dashboard</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<jsp:include page="/common/header.jsp" />
<div class="container mt-4">
    <div class="row">
        <div class="col-md-3"><jsp:include page="/common/navbar.jsp" /></div>
        <div class="col-md-9">
            <h3>Manager Dashboard</h3>
            <div class="row">
                <div class="col-sm-6">
                    <h5>Pending Leaves</h5>
                    <table class="table table-sm">
                        <thead><tr><th>Employee ID</th><th>From</th><th>To</th><th>Actions</th></tr></thead>
                        <tbody>
                        <c:forEach var="l" items="${leaves}">
                            <tr>
                                <td>${l.userId}</td>
                                <td>${l.fromDate}</td>
                                <td>${l.toDate}</td>
                                <td>
                                    <form method="post" action="${pageContext.request.contextPath}/manager/leave/approve" style="display:inline;">
                                        <input type="hidden" name="leaveId" value="${l.id}" />
                                        <button class="btn btn-success btn-sm">Approve</button>
                                    </form>
                                    <form method="post" action="${pageContext.request.contextPath}/manager/leave/reject" style="display:inline;">
                                        <input type="hidden" name="leaveId" value="${l.id}" />
                                        <button class="btn btn-danger btn-sm">Reject</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>

                <div class="col-sm-6">
                    <h5>Recent Timesheets</h5>
                    <table class="table table-sm">
                        <thead><tr><th>Emp</th><th>Date</th><th>Hours</th><th>Status</th></tr></thead>
                        <tbody>
                        <c:forEach var="t" items="${timesheets}">
                            <tr>
                                <td>${t.userId}</td>
                                <td>${t.date}</td>
                                <td>${t.totalHours}</td>
                                <td>${t.status}</td>
                            </tr>
                        </c:forEach>
                        </tbody>
                    </table>
                </div>
            </div>

        </div>
    </div>
</div>
<jsp:include page="/common/footer.jsp" />
</body>
</html>
