<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>药品管理</title>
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
<h2>药品管理</h2>
<form action="/drugs/queryDrugsList" method="get">
    <input type="text" name="name" placeholder="药品名称" />
    <input type="submit" value="查询" />
</form>
<table>
    <tr>
        <th>药品ID</th>
        <th>药品名称</th>
        <th>单价</th>
        <th>采购价</th>
        <th>库存数量</th>
        <th>供应商</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${drugsList}" var="drugs">
    <tr>
        <td>${drugs.drugsid}</td>
        <td>${drugs.name}</td>
        <td>${drugs.price}</td>
        <td>${drugs.purchaseprice}</td>
        <td>${drugs.num}</td>
        <td>${drugs.supplyunit}</td>
        <td>
            <a href="/drugs/toUpdate?id=${drugs.drugsid}">修改</a>
        </td>
    </tr>
    </c:forEach>
</table>
<div class="pagination">
    <c:if test="${page.pageNo > 1}">
        <a href="/drugs/queryDrugsList?pageNo=${page.pageNo - 1}">上一页</a>
    </c:if>
    <span>第 ${page.pageNo} 页 / 共 ${page.totalPages} 页</span>
    <c:if test="${page.pageNo < page.totalPages}">
        <a href="/drugs/queryDrugsList?pageNo=${page.pageNo + 1}">下一页</a>
    </c:if>
</div>
</body>
</html>