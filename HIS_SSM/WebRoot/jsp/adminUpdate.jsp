<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>修改用户</title>
<style>
* { margin: 0; padding: 0; box-sizing: border-box; }
body { font-family: "Microsoft YaHei", Arial, sans-serif; font-size: 14px; background: #f5f5f5; }
#contentWrap { background: #fff; border: 1px solid #ddd; margin: 20px; border-radius: 4px; box-shadow: 0 2px 8px rgba(0,0,0,0.1); }
.widget-header { height: 40px; background: linear-gradient(to bottom, #4A90D9, #357ABD); border-radius: 4px 4px 0 0; padding: 0 20px; line-height: 40px; color: #fff; font-size: 15px; font-weight: bold; }
.form-body { padding: 20px; }
.form-container { max-width: 500px; margin: 0 auto; }
.field { margin-bottom: 15px; display: flex; align-items: center; }
.field label { display: inline-block; width: 120px; text-align: right; margin-right: 15px; color: #666; font-weight: 500; }
.field input, .field select { padding: 8px 12px; border: 1px solid #ddd; border-radius: 4px; width: 250px; font-size: 14px; }
.field input:focus, .field select:focus { outline: none; border-color: #4A90D9; }
.field .btn { width: 250px; margin-left: 135px; background: #4A90D9; color: #fff; border: none; cursor: pointer; padding: 10px; font-size: 14px; border-radius: 4px; }
.field .btn:hover { background: #357ABD; }
.error { color: #E74C3C; font-size: 12px; margin-left: 135px; }
.back-btn { display: inline-block; margin-left: 135px; padding: 8px 20px; background: #f5f5f5; color: #666; border: 1px solid #ddd; border-radius: 4px; text-decoration: none; font-size: 14px; }
.back-btn:hover { background: #eee; }
</style>
</head>
<body>
<div id="contentWrap">
    <div class="widget-header">修改用户</div>
    <div class="form-body">
        <form action="update" method="post" class="form-container">
            <input type="hidden" name="id" value="${user.id}"/>
            <div class="field"><label>用户名：</label><input name="username" type="text" value="${user.username}" required/></div>
            <div class="field"><label>密码：</label><input name="password" type="password" value="${user.password}" required/></div>
            <div class="field"><label>真实姓名：</label><input name="realname" type="text" value="${user.realname}" required/></div>
            <div class="field"><label>用户类型：</label>
                <select name="role">
                    <c:forEach items="${roleList}" var="role">
                        <option value="${role.value}" ${user.role == role.value ? 'selected' : ''}>${role.name}</option>
                    </c:forEach>
                </select>
            </div>
            <div class="field"><label>联系电话：</label><input name="tel" type="text" value="${user.tel}"/></div>
            <div class="field"><label>年龄：</label><input name="age" type="number" value="${user.age}"/></div>
            <div class="field"><label>性别：</label>
                <select name="sex">
                    <option value="1" ${user.sex == '1' ? 'selected' : ''}>男</option>
                    <option value="2" ${user.sex == '2' ? 'selected' : ''}>女</option>
                </select>
            </div>
            <div class="field"><label>家庭住址：</label><input name="address" type="text" value="${user.address}"/></div>
            <div class="error">${message}</div>
            <div class="field"><input class="btn" type="submit" value="保存"/></div>
            <div><a href="queryUserList" class="back-btn">返回列表</a></div>
        </form>
    </div>
</div>
</body>
</html>