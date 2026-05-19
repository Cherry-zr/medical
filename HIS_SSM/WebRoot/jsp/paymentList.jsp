<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>缴费明细查询</title>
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
<h2>缴费明细查询</h2>
<form action="/payment/queryPaymentList" method="get">
    <input type="text" name="memberid" placeholder="会员ID" />
    <input type="submit" value="查询" />
</form>
<table>
    <tr>
        <th>缴费ID</th>
        <th>会员ID</th>
        <th>缴费金额</th>
        <th>余额</th>
        <th>缴费时间</th>
        <th>缴费类型</th>
        <th>操作人ID</th>
    </tr>
    <c:forEach items="${paymentList}" var="payment">
    <tr>
        <td>${payment.id}</td>
        <td>${payment.memberid}</td>
        <td>${payment.rechargeamount}</td>
        <td>${payment.balance}</td>
        <td>${payment.createdate}</td>
        <td>${payment.rechargemethod}</td>
        <td>${payment.userid}</td>
    </tr>
    </c:forEach>
</table>
<div class="pagination">
    <c:if test="${page.pageNo > 1}">
        <a href="/payment/queryPaymentList?pageNo=${page.pageNo - 1}&memberid=${param.memberid}">上一页</a>
    </c:if>
    <span>第 ${page.pageNo} 页 / 共 ${page.totalPages} 页</span>
    <c:if test="${page.pageNo < page.totalPages}">
        <a href="/payment/queryPaymentList?pageNo=${page.pageNo + 1}&memberid=${param.memberid}">下一页</a>
    </c:if>
</div>
</body>
</html>
