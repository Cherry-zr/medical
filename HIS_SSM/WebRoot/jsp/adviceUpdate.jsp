<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>修改诊断</title>
<style>
body { font-family: Arial, sans-serif; }
.pageTitle { font-size: 18px; font-weight: bold; margin-bottom: 20px; }
.field { margin-bottom: 15px; }
.field label { display: inline-block; width: 100px; text-align: right; margin-right: 10px; vertical-align: top; }
.field input, .field textarea { padding: 5px; width: 260px; }
.field textarea { height: 80px; }
.field .btn { width: 272px; background: #2E86DE; color: white; border: none; cursor: pointer; padding: 8px; }
.back-btn { display: inline-block; margin-left: 115px; color: #2E86DE; text-decoration: none; }
.error { color: red; font-size: 12px; }
</style>
</head>
<body>
<div id="contentWrap">
    <div class="pageTitle">修改诊断</div>
    <form action="update" method="post">
        <div class="field"><label>诊断ID：</label><input name="daid" type="text" value="${advice.daid}" readonly/></div>
        <div class="field"><label>挂号ID：</label><input name="roid" type="text" value="${advice.roid}"/></div>
        <div class="field"><label>会员ID：</label><input name="memberid" type="text" value="${advice.memberid}" required/></div>
        <div class="field"><label>医生ID：</label><input name="docid" type="text" value="${advice.docid}" required/></div>
        <div class="field"><label>诊断结果：</label><textarea name="results">${advice.results}</textarea></div>
        <div class="field"><label>处方：</label><textarea name="prescription">${advice.prescription}</textarea></div>
        <div class="field"><label>状态：</label><input name="status" type="text" value="${advice.status}"/></div>
        <div class="field"><span class="error">${message}</span></div>
        <div class="field"><input class="btn" type="submit" value="保存"/></div>
        <div class="field"><a href="queryAdviceList" class="back-btn">返回列表</a></div>
    </form>
</div>
</body>
</html>
