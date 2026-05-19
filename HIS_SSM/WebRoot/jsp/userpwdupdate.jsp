<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>修改密码</title>
<style>
body { font-family: Arial, sans-serif; }
.pageTitle { font-size: 18px; font-weight: bold; margin-bottom: 20px; }
.field { margin-bottom: 15px; }
.field label { display: inline-block; width: 120px; text-align: right; margin-right: 10px; }
.field input { padding: 5px; width: 200px; }
.field .btn { width: 218px; background: #2E86DE; color: white; border: none; cursor: pointer; padding: 8px; }
.error { color: red; font-size: 12px; }
</style>
</head>
<body>
<div id="contentWrap">
    <div class="pageTitle">修改密码</div>
    <form action="updatePwd" method="post">
        <div class="field"><label>原始密码：</label><input name="password1" type="password" required/></div>
        <div class="field"><label>新密码：</label><input name="password2" type="password" required/></div>
        <div class="field"><label>确认密码：</label><input name="password3" type="password" required/></div>
        <div class="field"><span class="error">${message}</span></div>
        <div class="field"><input class="btn" type="submit" value="保存"/></div>
    </form>
</div>
</body>
</html>