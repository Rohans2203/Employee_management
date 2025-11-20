<%@ page contentType="text/html;charset=UTF-8" %>
<%
    if (session.getAttribute("userId") == null || !"manager".equals(session.getAttribute("role"))) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }
%>
<!doctype html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Approve Leave</title>
</head>
<body>
<jsp:include page="/common/header.jsp" />
<div class="container mt-4">
    <div class="row">
        <div class="col-md-3"><jsp:include page="/common/navbar.jsp" /></div>
        <div class="col-md-9">
            <h3>Approve/Reject Leaves</h3>
            <p>Use manager dashboard to approve/reject.</p>
        </div>
    </div>
</div>
<jsp:include page="/common/footer.jsp" />
</body>
</html>
