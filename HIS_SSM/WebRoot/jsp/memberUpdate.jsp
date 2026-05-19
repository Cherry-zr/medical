<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>修改会员</title>
<style>
body { font-family: Arial, sans-serif; }
.pageTitle { font-size: 18px; font-weight: bold; margin-bottom: 20px; }
.field { margin-bottom: 15px; }
.field label { display: inline-block; width: 100px; text-align: right; margin-right: 10px; }
.field input, .field select { padding: 5px; width: 220px; }
.field .btn { width: 232px; background: #2E86DE; color: white; border: none; cursor: pointer; padding: 8px; }
.back-btn { display: inline-block; margin-left: 115px; color: #2E86DE; text-decoration: none; }
.error { color: red; font-size: 12px; }
</style>
</head>
<body>
<div id="contentWrap">
    <div class="pageTitle">修改会员</div>
    <form action="update" method="post">
        <div class="field"><label>会员ID：</label><input name="memberid" type="text" value="${member.memberid}" readonly/></div>
        <div class="field"><label>登录名：</label><input name="name" type="text" value="${member.name}" required/></div>
        <div class="field"><label>密码：</label><input name="password" type="text" value="${member.password}" required/></div>
        <div class="field"><label>角色：</label><input name="role" type="text" value="${member.role}" required/></div>
        <div class="field"><label>姓名：</label><input name="realname" type="text" value="${member.realname}" required/></div>
        <div class="field"><label>身份证：</label><input name="credit" type="text" value="${member.credit}"/></div>
        <div class="field"><label>性别：</label>
            <select name="sex">
                <c:forEach items="${sexList}" var="item">
                    <option value="${item.value}" <c:if test="${item.value == member.sex}">selected</c:if>>${item.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="field"><label>年龄：</label><input name="age" type="number" min="0" max="150" value="${member.age}"/></div>
        <div class="field"><label>电话：</label><input name="tel" type="text" value="${member.tel}"/></div>
        <div class="field"><label>余额：</label><input name="balance" type="number" step="0.01" min="0" value="${member.balance}"/></div>
        <div class="field"><label>过敏史：</label><input name="anaphylaxis" type="text" value="${member.anaphylaxis}"/></div>
        <div class="field"><span class="error">${message}</span></div>
        <div class="field"><input class="btn" type="submit" value="保存"/></div>
        <div class="field"><a href="queryMemberList" class="back-btn">返回列表</a></div>
    </form>
</div>
</body>
</html>
