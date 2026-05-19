<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>社区医疗管理系统 - 登录</title>
<style>
body { font-family: Arial, sans-serif; background: #f0f0f0; }
#wrap { width: 400px; margin: 100px auto; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
#header { height: 60px; background: #2E86DE; border-radius: 4px; margin-bottom: 20px; }
#header h1 { color: white; text-align: center; line-height: 60px; margin: 0; }
.content { text-align: center; }
.field { margin-bottom: 15px; }
.field label { display: inline-block; width: 80px; text-align: right; margin-right: 10px; }
.field input { width: 200px; padding: 8px; border: 1px solid #ddd; border-radius: 4px; }
.field .btn { width: 218px; background: #2E86DE; color: white; border: none; cursor: pointer; }
.field .btn:hover { background: #1E6BC4; }
.error { color: red; font-size: 12px; }
.toggle-pwd { padding: 8px 12px; background: #f0f0f0; border: 1px solid #ddd; border-radius: 4px; cursor: pointer; margin-left: 5px; }
.toggle-pwd:hover { background: #e0e0e0; }
</style>
</head>
<body>
<div id="wrap">
    <div id="header"><h1>社区医疗管理系统</h1></div>
    <div id="content-wrap">
        <div class="content">
            <form action="login" method="post">
                <div class="field"><label>账户：</label><input class="username" name="username" type="text" required/></div>
                <div class="field"><label>密码：</label><input class="password" name="password" type="password" required/><button type="button" class="toggle-pwd" onclick="togglePassword()">显示</button></div>
                <div class="field"><span class="error">${message}</span></div>
                <div class="field"><input class="btn" type="submit" value="登录"/></div>
            </form>
        </div>
    </div>
    <div id="footer"></div>
</div>
    <script>
        function togglePassword() {
            var passwordField = document.querySelector('.password');
            var toggleBtn = document.querySelector('.toggle-pwd');
            if (passwordField.type === 'password') {
                passwordField.type = 'text';
                toggleBtn.innerHTML = '隐藏';
            } else {
                passwordField.type = 'password';
                toggleBtn.innerHTML = '显示';
            }
        }
    </script>
</body>
</html>