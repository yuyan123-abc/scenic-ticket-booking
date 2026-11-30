<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><title>门票列表</title></head><body>
<h1>可预约门票</h1><c:if test="${not empty error}"><p style="color:#c00">${error}</p></c:if>
<table border="1" cellpadding="8"><tr><th>票种</th><th>价格</th><th>库存</th><th>有效期</th></tr>
<c:forEach items="${tickets}" var="t"><tr><td>${t.name}</td><td>${t.price}</td><td>${t.stock}</td><td>${t.validUntil}</td></tr></c:forEach></table>
<h2>新增预约</h2><form action="${pageContext.request.contextPath}/reservations/add" method="post">
<input type="hidden" name="ticketId" value="1">
<p>游客姓名：<input name="visitorName"></p>
<p>参观日期：<input type="date" name="visitDate"></p>
<p><button>提交预约</button></p></form>
<p><a href="${pageContext.request.contextPath}/reservations">查看预约</a> |
<a href="${pageContext.request.contextPath}/guides">导览路线</a> |
<a href="${pageContext.request.contextPath}/logout">注销</a></p></body></html>
