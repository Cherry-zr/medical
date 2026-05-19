<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>医生诊断管理</title>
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
<h2>医生诊断管理</h2>
<form action="/advice/queryAdviceList" method="get">
    <input type="text" name="memberid" placeholder="会员ID" />
    <input type="text" name="docid" placeholder="医生ID" />
    <input type="submit" value="查询" />
</form>
<table>
    <tr>
        <th>诊断ID</th>
        <th>会员ID</th>
        <th>医生ID</th>
        <th>诊断结果</th>
        <th>处方</th>
        <th>诊断时间</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${adviceList}" var="advice">
    <tr>
        <td>${advice.daid}</td>
        <td>${advice.memberid}</td>
        <td>${advice.docid}</td>
        <td>${advice.results}</td>
        <td>${advice.prescription}</td>
        <td>${advice.createdate}</td>
        <td>
            <a href="/advice/toUpdate?id=${advice.daid}">修改</a>
        </td>
    </tr>
    </c:forEach>
</table>
<div class="pagination">
    <c:if test="${page.pageNo > 1}">
        <a href="/advice/queryAdviceList?pageNo=${page.pageNo - 1}">上一页</a>
    </c:if>
    <span>第 ${page.pageNo} 页 / 共 ${page.totalPages} 页</span>
    <c:if test="${page.pageNo < page.totalPages}">
        <a href="/advice/queryAdviceList?pageNo=${page.pageNo + 1}">下一页</a>
    </c:if>
</div>
</body>
</html>