<%@ page isErrorPage="true" contentType="text/html;charset=UTF-8" %>
<!doctype html>
<html>
<head>
    <meta charset="utf-8"/>
    <title>Error</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<div class="container mt-5">
    <div class="alert alert-danger">
        <h4 class="alert-heading">An error occurred</h4>
        <p>${requestScope['javax.servlet.error.message']}</p>
        <hr />
        <p class="mb-0">If this persists contact your administrator.</p>
    </div>
</div>
</body>
</html>
