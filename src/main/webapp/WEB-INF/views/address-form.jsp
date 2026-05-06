<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Cập nhật địa chỉ</title>
  <style>
    .error { color: red; font-style: italic; }
    .form-group { margin-bottom: 15px; }
  </style>
</head>
<body>
<h2>Thông tin giao hàng</h2>

<form:form action="update-address" modelAttribute="addressDto" method="post">
  <div class="form-group">
    <label>Tên người nhận:</label><br/>
    <form:input path="receiverName" />
    <form:errors path="receiverName" cssClass="error" />
  </div>

  <div class="form-group">
    <label>Địa chỉ chi tiết:</label><br/>
    <form:textarea path="detailedAddress" />
    <form:errors path="detailedAddress" cssClass="error" />
  </div>

  <button type="submit">Cập nhật</button>
</form:form>
</body>
</html>