<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><title>预约列表</title></head><body>
<h1>预约记录</h1><c:if test="${not empty error}"><p style="color:#c00">${error}</p></c:if>
<table border="1" cellpadding="8"><tr><th>编号</th><th>票种</th><th>游客</th><th>日期</th><th>状态</th><th>核销</th></tr>
<c:forEach items="${reservations}" var="r"><tr><td>${r.id}</td><td>${r.ticketName}</td><td>${r.visitorName}</td>
<td>${r.visitDate}</td><td>${r.status}</td>
<td><form action="${pageContext.request.contextPath}/checkin" method="post"><input type="hidden" name="reservationId" value="${r.id}"><button>核销</button></form></td>
</tr></c:forEach></table><p><a href="${pageContext.request.contextPath}/tickets">返回门票列表</a></p></body></html>
