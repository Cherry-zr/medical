<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>科室管理</title>
<style>
body { font-family: Arial, sans-serif; }
table { border-collapse: collapse; width: 100%; }
th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
th { background-color: #f2f2f2; }
.pagination { margin-top: 20px; }
.pagination a { margin-right: 10px; }
</style>
<script type="text/javascript">
function deleteDept(id) {
    if (confirm("确认删除该科室吗？")) {
        window.location.href = "/department/delete?id=" + encodeURIComponent(id);
    }
}
</script>
</head>
<body>
<h2>科室管理</h2>
<form action="/department/queryDeptList" method="get">
    <input type="text" name="name" placeholder="科室名称" />
    <input type="submit" value="查询" />
</form>
<table>
    <tr>
        <th>科室ID</th>
        <th>科室名称</th>
        <th>创建时间</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${deptList}" var="dept">
    <tr>
        <td>${dept.departid}</td>
        <td>${dept.name}</td>
        <td>${dept.createdate}</td>
        <td>
            <a href="/department/toUpdate?id=${dept.departid}">修改</a>
            <a href="javascript:deleteDept('${dept.departid}')">删除</a>
        </td>
    </tr>
    </c:forEach>
</table>
<div class="pagination">
    <c:if test="${page.pageNo > 1}">
        <a href="/department/queryDeptList?pageNo=${page.pageNo - 1}">上一页</a>
    </c:if>
    <span>第 ${page.pageNo} 页 / 共 ${page.totalPages} 页</span>
    <c:if test="${page.pageNo < page.totalPages}">
        <a href="/department/queryDeptList?pageNo=${page.pageNo + 1}">下一页</a>
    </c:if>
</div>
</body>
</html>
