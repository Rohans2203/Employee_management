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
    <title>Add Timesheet</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<jsp:include page="/common/header.jsp" />
<div class="container mt-4">
    <div class="row">
        <div class="col-md-3"><jsp:include page="/common/navbar.jsp" /></div>
        <div class="col-md-9">
            <h3>Add Timesheet</h3>
            <c:if test="${not empty error}">
                <div class="alert alert-danger">${error}</div>
            </c:if>
            <form method="post" action="${pageContext.request.contextPath}/employee/timesheet/add">
                <div class="mb-3">
                    <label>Date</label>
                    <input class="form-control" type="date" name="date" required/>
                </div>
                <div class="mb-3">
                    <label>Start Time</label>
                    <input class="form-control" type="time" name="startTime" required/>
                </div>
                <div class="mb-3">
                    <label>End Time</label>
                    <input class="form-control" type="time" name="endTime" required/>
                </div>
                <button class="btn btn-primary">Submit</button>
            </form>
        </div>
    </div>
</div>
<jsp:include page="/common/footer.jsp" />
</body>
</html>
