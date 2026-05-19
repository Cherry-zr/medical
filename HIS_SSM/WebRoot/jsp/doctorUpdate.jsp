<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>修改医生</title>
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
    <div class="pageTitle">修改医生</div>
    <form action="update" method="post">
        <div class="field"><label>医生ID：</label><input name="docid" type="text" value="${doctor.docid}" readonly/></div>
        <div class="field"><label>登录名：</label><input name="name" type="text" value="${doctor.name}" required/></div>
        <div class="field"><label>密码：</label><input name="password" type="text" value="${doctor.password}" required/></div>
        <div class="field"><label>角色：</label><input name="role" type="text" value="${doctor.role}" required/></div>
        <div class="field"><label>姓名：</label><input name="realname" type="text" value="${doctor.realname}" required/></div>
        <div class="field"><label>科室：</label>
            <select name="departid" required>
                <c:forEach items="${deptList}" var="dept">
                    <option value="${dept.departid}" <c:if test="${dept.departid == doctor.departid}">selected</c:if>>${dept.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="field"><label>职称：</label>
            <select name="positional">
                <c:forEach items="${positionalList}" var="item">
                    <option value="${item.name}" <c:if test="${item.name == doctor.positional}">selected</c:if>>${item.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="field"><label>性别：</label>
            <select name="sex">
                <c:forEach items="${sexList}" var="item">
                    <option value="${item.value}" <c:if test="${item.value == doctor.sex}">selected</c:if>>${item.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="field"><label>年龄：</label><input name="age" type="number" min="0" max="150" value="${doctor.age}"/></div>
        <div class="field"><label>电话：</label><input name="tel" type="text" value="${doctor.tel}"/></div>
        <div class="field"><span class="error">${message}</span></div>
        <div class="field"><input class="btn" type="submit" value="保存"/></div>
        <div class="field"><a href="queryDoctorList" class="back-btn">返回列表</a></div>
    </form>
</div>
</body>
</html>
