<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>修改结算</title>
<style>
body { font-family: Arial, sans-serif; }
.pageTitle { font-size: 18px; font-weight: bold; margin-bottom: 20px; }
.field { margin-bottom: 15px; }
.field label { display: inline-block; width: 100px; text-align: right; margin-right: 10px; }
.field input { padding: 5px; width: 220px; }
.field .btn { width: 232px; background: #2E86DE; color: white; border: none; cursor: pointer; padding: 8px; }
.back-btn { display: inline-block; margin-left: 115px; color: #2E86DE; text-decoration: none; }
.error { color: red; font-size: 12px; }
</style>
</head>
<body>
<div id="contentWrap">
    <div class="pageTitle">修改结算</div>
    <form action="update" method="post">
        <div class="field"><label>结算ID：</label><input name="id" type="text" value="${settle.id}" readonly/></div>
        <div class="field"><label>会员ID：</label><input name="memberid" type="text" value="${settle.memberid}" required/></div>
        <div class="field"><label>挂号ID：</label><input name="roid" type="text" value="${settle.roid}"/></div>
        <div class="field"><label>结算金额：</label><input name="settleamount" type="number" step="0.01" min="0" value="${settle.settleamount}" required/></div>
        <div class="field"><label>操作人ID：</label><input name="userid" type="text" value="${settle.userid}"/></div>
        <div class="field"><span class="error">${message}</span></div>
        <div class="field"><input class="btn" type="submit" value="保存"/></div>
        <div class="field"><a href="querySettleList" class="back-btn">返回列表</a></div>
    </form>
</div>
</body>
</html>
