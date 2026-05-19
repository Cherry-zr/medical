<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>挂号管理</title>
<style>
body { font-family: Arial, sans-serif; }
.pageTitle { font-size: 18px; font-weight: bold; margin-bottom: 20px; }
.seachform { list-style: none; padding: 0; margin: 0 0 20px 0; }
.seachform li { display: inline-block; margin-right: 15px; }
.table-widget table { width: 100%; border-collapse: collapse; }
.table-widget th, .table-widget td { border: 1px solid #ddd; padding: 8px; text-align: center; }
.table-widget th { background: #f5f5f5; }
.pagination { margin-top: 20px; text-align: center; }
</style>
</head>
<body>
<div id="contentWrap">
    <div class="pageTitle">挂号管理</div>
    <form action="queryOrderList" method="get">
        <ul class="seachform">
            <li><label>会员ID</label><input name="memberid" type="text" value="${param.memberid}"/></li>
            <li><label>状态</label>
                <select name="status">
                    <option value="">全部</option>
                    <option value="01" ${param.status == '01' ? 'selected' : ''}>挂号成功</option>
                    <option value="02" ${param.status == '02' ? 'selected' : ''}>已看病</option>
                    <option value="03" ${param.status == '03' ? 'selected' : ''}>已缴费</option>
                    <option value="04" ${param.status == '04' ? 'selected' : ''}>已发放药品</option>
                </select>
            </li>
            <li><input type="submit" value="查询"/></li>
            <li><a href="toAdd">新增挂号</a></li>
        </ul>
    </form>
    <div class="table-widget">
        <table>
            <thead>
                <th>挂号ID</th>
                <th>会员ID</th>
                <th>科室ID</th>
                <th>医生ID</th>
                <th>挂号时间</th>
                <th>状态</th>
                <th>操作时间</th>
            </thead>
            <tbody>
                <c:forEach items="${orderList}" var="order">
                    <tr>
                        <td>${order.roid}</td>
                        <td>${order.memberid}</td>
                        <td>${order.departid}</td>
                        <td>${order.docid}</td>
                        <td>${order.rotime}</td>
                        <td>
                            <c:choose>
                                <c:when test="${order.status == '01'}">挂号成功</c:when>
                                <c:when test="${order.status == '02'}">已看病</c:when>
                                <c:when test="${order.status == '03'}">已缴费</c:when>
                                <c:when test="${order.status == '04'}">已发放药品</c:when>
                            </c:choose>
                        </td>
                        <td>${order.optime}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <div class="pagination">
            <c:if test="${page.pageNo > 1}"><a href="queryOrderList?pageNo=${page.pageNo - 1}">上一页</a></c:if>
            <span>第 ${page.pageNo} / ${page.totalPages} 页</span>
            <c:if test="${page.pageNo < page.totalPages}"><a href="queryOrderList?pageNo=${page.pageNo + 1}">下一页</a></c:if>
        </div>
    </div>
</div>
</body>
</html>