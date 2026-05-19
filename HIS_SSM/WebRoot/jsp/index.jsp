<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>社区医疗管理系统 - 主界面</title>
<style>
body { font-family: Arial, sans-serif; margin: 0; padding: 0; }
#header { height: 60px; background: #2E86DE; color: white; padding: 0 20px; line-height: 60px; }
#header h1 { float: left; margin: 0; font-size: 20px; }
#header .right { float: right; }
#header a { color: white; margin-left: 20px; text-decoration: none; }
#header a:hover { text-decoration: underline; }
#menu { width: 200px; float: left; background: #f5f5f5; min-height: 500px; padding-top: 20px; }
#menu ul { list-style: none; padding: 0; margin: 0; }
#menu li { margin-bottom: 5px; }
#menu a { display: block; padding: 10px 20px; color: #333; text-decoration: none; }
#menu a:hover { background: #ddd; }
#content { margin-left: 200px; padding: 20px; }
</style>
</head>
<body>
<div id="header">
    <h1>社区医疗管理系统</h1>
    <div class="right">
        <span>欢迎：${user.realname}</span>
        <a href="userpwdupdate">修改密码</a>
        <a href="logout">注销</a>
    </div>
</div>
<div id="menu">
    <ul>
        <li><a href="/user/queryUserList">用户信息管理</a></li>
        <li><a href="/department/queryDeptList">科室管理</a></li>
        <li><a href="/doctor/queryDoctorList">医生管理</a></li>
        <li><a href="/drugs/queryDrugsList">药品管理</a></li>
        <li><a href="/member/queryMemberList">会员管理</a></li>
        <li><a href="/register/queryOrderList">挂号管理</a></li>
        <li><a href="/advice/queryAdviceList">医生诊断管理</a></li>
        <li><a href="/settle/querySettleList">费用结算</a></li>
        <li><a href="/drugs/queryDrugsStor">药品发放</a></li>
        <li><a href="/payment/queryPaymentList">缴费明细查询</a></li>
    </ul>
</div>
<div id="content">
    <h2>欢迎使用社区医疗管理系统</h2>
    <p>请从左侧菜单选择功能模块进行操作。</p>
</div>
</body>
</html>