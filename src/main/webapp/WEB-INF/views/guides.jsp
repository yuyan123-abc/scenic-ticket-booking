<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><title>导览路线</title></head><body>
<h1>导览路线</h1><table border="1" cellpadding="8"><tr><th>名称</th><th>景点</th><th>时长(分钟)</th></tr>
<c:forEach items="${guides}" var="g"><tr><td>${g.name}</td><td>${g.spots}</td><td>${g.minutes}</td></tr></c:forEach>
</table><p><a href="${pageContext.request.contextPath}/tickets">返回</a></p></body></html>
