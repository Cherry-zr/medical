<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>用户管理</title>
<style>
* { margin: 0; padding: 0; box-sizing: border-box; }
body { font-family: "Microsoft YaHei", Arial, sans-serif; font-size: 14px; background: #f5f5f5; }
#contentWrap { background: #fff; border: 1px solid #ddd; margin: 20px; border-radius: 4px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
.widget-header { height: 40px; background: linear-gradient(to bottom, #4A90D9, #357ABD); border-radius: 4px 4px 0 0; padding: 0 20px; line-height: 40px; color: #fff; font-size: 15px; font-weight: bold; }
.querybody { padding: 20px; }
.search-bar { background: #f9f9f9; border: 1px solid #e8e8e8; padding: 15px 20px; border-radius: 4px; margin-bottom: 20px; }
.search-bar ul { list-style: none; display: flex; flex-wrap: wrap; align-items: center; }
.search-bar li { margin-right: 20px; display: flex; align-items: center; }
.search-bar label { margin-right: 8px; color: #666; font-weight: 500; }
.search-bar input[type="text"] { padding: 6px 10px; border: 1px solid #ddd; border-radius: 4px; width: 150px; font-size: 14px; }
.search-bar select { padding: 6px 10px; border: 1px solid #ddd; border-radius: 4px; font-size: 14px; min-width: 120px; }
.search-bar input[type="submit"], .add-btn { padding: 6px 16px; background: #4A90D9; color: #fff; border: none; border-radius: 4px; cursor: pointer; font-size: 14px; }
.search-bar input[type="submit"]:hover, .add-btn:hover { background: #357ABD; }
.add-btn { text-decoration: none; display: inline-block; }
.table-container { overflow-x: auto; }
.table-widget table { width: 100%; border-collapse: collapse; border: 1px solid #ddd; }
.table-widget th { background: #f5f5f5; padding: 10px; text-align: center; font-weight: bold; color: #333; border-bottom: 2px solid #ddd; }
.table-widget td { padding: 10px; text-align: center; border-bottom: 1px solid #eee; }
.table-widget tr:hover { background: #f9f9f9; }
.table-widget a { margin: 0 8px; text-decoration: none; color: #4A90D9; }
.table-widget a:hover { text-decoration: underline; }
.icon-edit, .icon-delete { display: inline-block; width: 16px; height: 16px; }
.icon-edit::before { content: '✎'; color: #4A90D9; }
.icon-delete::before { content: '✕'; color: #E74C3C; }
.pagination { margin-top: 20px; text-align: center; color: #666; }
.pagination a { margin: 0 5px; padding: 4px 10px; border: 1px solid #ddd; border-radius: 4px; text-decoration: none; color: #666; }
.pagination a:hover { background: #f5f5f5; }
.pagination span { margin: 0 5px; }
</style>
<script type="text/javascript">
function deleteUser(id) {
    if (confirm('确定要删除该用户吗？')) {
        window.location.href = 'delete?id=' + id;
    }
}
</script>
</head>
<body>
<div id="contentWrap">
    <div class="widget-header">用户管理</div>
    <div class="querybody">
        <div class="search-bar">
            <form action="queryUserList" method="post">
                <ul>
                    <li><label>用户ID</label><input id="id" name="id" type="text" value="${userssm.id}" /></li>
                    <li><label>用户名称</label><input id="username" name="username" type="text" value="${userssm.username}" /></li>
                    <li><label>用户类型</label>
                        <select name="role">
                            <option value="">全部</option>
                            <c:forEach items="${roleList}" var="role">
                                <option value="${role.value}" ${userssm.role == role.value ? 'selected' : ''}>${role.name}</option>
                            </c:forEach>
                        </select>
                    </li>
                    <li><input type="submit" value="查询"/></li>
                    <li><a href="toAdd" class="add-btn">添加用户</a></li>
                </ul>
            </form>
        </div>
        <div class="table-container">
            <table class="table-widget">
                <thead>
                    <tr>
                        <th>用户ID</th>
                        <th>用户名</th>
                        <th>姓名</th>
                        <th>用户类型</th>
                        <th>联系电话</th>
                        <th>年龄</th>
                        <th>家庭住址</th>
                        <th>操作</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${userList}" var="user">
                        <tr>
                            <td>${user.id}</td>
                            <td>${user.username}</td>
                            <td>${user.realname}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${user.role == '01'}">管理员</c:when>
                                    <c:when test="${user.role == '02'}">服务台员工</c:when>
                                    <c:when test="${user.role == '03'}">药剂师</c:when>
                                    <c:when test="${user.role == '04'}">医生</c:when>
                                    <c:when test="${user.role == '05'}">会员</c:when>
                                    <c:otherwise>未知</c:otherwise>
                                </c:choose>
                            </td>
                            <td>${user.tel}</td>
                            <td>${user.age}</td>
                            <td>${user.address}</td>
                            <td>
                                <a href="toUpdate?id=${user.id}" class="icon-edit" title="修改"></a>
                                <a href="javascript:deleteUser('${user.id}')" class="icon-delete" title="删除"></a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
        <div class="pagination">
            <c:if test="${page.pageNo > 1}">
                <a href="queryUserList?pageNo=${page.pageNo - 1}&id=${userssm.id}&username=${userssm.username}&role=${userssm.role}">上一页</a>
            </c:if>
            <span>第 ${page.pageNo} / ${page.totalPages} 页</span>
            <span>显示条数:</span>
            <span>${page.pageSize}</span>
            <c:if test="${page.pageNo < page.totalPages}">
                <a href="queryUserList?pageNo=${page.pageNo + 1}&id=${userssm.id}&username=${userssm.username}&role=${userssm.role}">下一页</a>
            </c:if>
        </div>
    </div>
</div>
</body>
</html>