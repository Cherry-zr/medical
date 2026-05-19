<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>费用结算</title>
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
<h2>费用结算</h2>
<form action="/settle/querySettleList" method="get">
    <input type="text" name="memberid" placeholder="会员ID" />
    <input type="submit" value="查询" />
</form>
<table>
    <tr>
        <th>结算ID</th>
        <th>会员ID</th>
        <th>结算金额</th>
        <th>结算时间</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${settleList}" var="settle">
    <tr>
        <td>${settle.id}</td>
        <td>${settle.memberid}</td>
        <td>${settle.settleamount}</td>
        <td>${settle.createdate}</td>
        <td>
            <a href="/settle/toUpdate?id=${settle.id}">修改</a>
        </td>
    </tr>
    </c:forEach>
</table>
<div class="pagination">
    <c:if test="${page.pageNo > 1}">
        <a href="/settle/querySettleList?pageNo=${page.pageNo - 1}">上一页</a>
    </c:if>
    <span>第 ${page.pageNo} 页 / 共 ${page.totalPages} 页</span>
    <c:if test="${page.pageNo < page.totalPages}">
        <a href="/settle/querySettleList?pageNo=${page.pageNo + 1}">下一页</a>
    </c:if>
</div>
</body>
</html>