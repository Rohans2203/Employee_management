<%@ page session="false" %>
<%-- minimal navbar depending on role --%>
<div class="list-group">
    <c:choose>
        <c:when test="${sessionScope.role == 'manager'}">
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/manager/home">Dashboard</a>
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/manager/employees">Employee List</a>
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/manager/timesheets">Review Timesheets</a>
        </c:when>
        <c:otherwise>
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/employee/home">Home</a>
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/employee/profile">Profile</a>
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/employee/timesheet/add">Add Timesheet</a>
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/employee/timesheets">Timesheets</a>
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/employee/leave/request">Request Leave</a>
            <a class="list-group-item list-group-item-action" href="${pageContext.request.contextPath}/employee/leaves">Leaves</a>
        </c:otherwise>
    </c:choose>
</div>
