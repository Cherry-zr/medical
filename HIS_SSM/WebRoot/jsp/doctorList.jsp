<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>医生管理</title>
<style>
body { font-family: Arial, sans-serif; }
table { border-collapse: collapse; width: 100%; }
th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
th { background-color: #f2f2f2; }
.pagination { margin-top: 20px; }
.pagination a { margin-right: 10px; }
</style>
</head>
<body>
<h2>医生管理</h2>
<form action="/doctor/queryDoctorList" method="get">
    <input type="text" name="realname" placeholder="医生姓名" />
    <select name="departid">
        <option value="">选择科室</option>
        <c:forEach items="${deptList}" var="dept">
        <option value="${dept.departid}">${dept.name}</option>
        </c:forEach>
    </select>
    <input type="submit" value="查询" />
</form>
<table>
    <tr>
        <th>医生ID</th>
        <th>医生姓名</th>
        <th>性别</th>
        <th>所属科室</th>
        <th>职称</th>
        <th>联系电话</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${doctorList}" var="doctor">
    <tr>
        <td>${doctor.docid}</td>
        <td>${doctor.realname}</td>
        <td>${doctor.sex}</td>
        <td>${doctor.departid}</td>
        <td>${doctor.positional}</td>
        <td>${doctor.tel}</td>
        <td>
            <a href="/doctor/toUpdate?id=${doctor.docid}">修改</a>
        </td>
    </tr>
    </c:forEach>
</table>
<div class="pagination">
    <c:if test="${page.pageNo > 1}">
        <a href="/doctor/queryDoctorList?pageNo=${page.pageNo - 1}">上一页</a>
    </c:if>
    <span>第 ${page.pageNo} 页 / 共 ${page.totalPages} 页</span>
    <c:if test="${page.pageNo < page.totalPages}">
        <a href="/doctor/queryDoctorList?pageNo=${page.pageNo + 1}">下一页</a>
    </c:if>
</div>
</body>
</html>