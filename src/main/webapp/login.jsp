<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html><html><head><meta charset="UTF-8"><title>景区门票预约与导览 · 登录</title>
<style>body{font-family:Arial,sans-serif;padding:40px}input{padding:8px;margin:6px 0;width:240px}.btn{background:#007acc;color:#fff;padding:8px 18px;border:0}.err{color:#c00}</style>
</head><body><h1>景区门票预约与导览系统</h1>
<c:if test="${not empty error}"><p class="err">${error}</p></c:if>
<form action="${pageContext.request.contextPath}/login" method="post">
<p>用户名：<input name="username" value="staff"></p>
<p>密码：<input type="password" name="password" value="123456"></p>
<p><button class="btn">登录</button></p></form></body></html>
