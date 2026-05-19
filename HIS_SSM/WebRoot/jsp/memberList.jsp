<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>会员管理</title>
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
<h2>会员管理</h2>
<form action="/member/queryMemberList" method="get">
    <input type="text" name="realname" placeholder="会员姓名" />
    <input type="text" name="tel" placeholder="联系电话" />
    <input type="submit" value="查询" />
</form>
<table>
    <tr>
        <th>会员ID</th>
        <th>会员姓名</th>
        <th>性别</th>
        <th>联系电话</th>
        <th>余额</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${memberList}" var="member">
    <tr>
        <td>${member.memberid}</td>
        <td>${member.realname}</td>
        <td>${member.sex}</td>
        <td>${member.tel}</td>
        <td>${member.balance}</td>
        <td>
            <a href="/member/toUpdate?id=${member.memberid}">修改</a>
        </td>
    </tr>
    </c:forEach>
</table>
<div class="pagination">
    <c:if test="${page.pageNo > 1}">
        <a href="/member/queryMemberList?pageNo=${page.pageNo - 1}">上一页</a>
    </c:if>
    <span>第 ${page.pageNo} 页 / 共 ${page.totalPages} 页</span>
    <c:if test="${page.pageNo < page.totalPages}">
        <a href="/member/queryMemberList?pageNo=${page.pageNo + 1}">下一页</a>
    </c:if>
</div>
</body>
</html>