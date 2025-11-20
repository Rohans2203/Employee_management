<%@ page contentType="text/html;charset=UTF-8" %>
<%
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
%>
<!doctype html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Request Leave</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<jsp:include page="/common/header.jsp" />
<div class="container mt-4">
    <div class="row">
        <div class="col-md-3"><jsp:include page="/common/navbar.jsp" /></div>
        <div class="col-md-9">
            <h3>Request Leave</h3>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            <form method="post" action="${pageContext.request.contextPath}/employee/leave/request">
                <div class="mb-3">
                    <label>From</label>
                    <input class="form-control" type="date" name="fromDate" required/>
                </div>
                <div class="mb-3">
                    <label>To</label>
                    <input class="form-control" type="date" name="toDate" required/>
                </div>
                <div class="mb-3">
                    <label>Reason</label>
                    <textarea class="form-control" name="reason" rows="3"></textarea>
                </div>
                <button class="btn btn-primary">Request</button>
            </form>
        </div>
    </div>
</div>
<jsp:include page="/common/footer.jsp" />
</body>
</html>
