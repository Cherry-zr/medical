<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>修改药品</title>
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
    <div class="pageTitle">修改药品</div>
    <form action="update" method="post">
        <div class="field"><label>药品ID：</label><input name="drugsid" type="text" value="${drugs.drugsid}" readonly/></div>
        <div class="field"><label>药品名称：</label><input name="name" type="text" value="${drugs.name}" required/></div>
        <div class="field"><label>单价：</label><input name="price" type="number" step="0.01" min="0" value="${drugs.price}" required/></div>
        <div class="field"><label>采购价：</label><input name="purchaseprice" type="number" step="0.01" min="0" value="${drugs.purchaseprice}" required/></div>
        <div class="field"><label>库存：</label><input name="num" type="number" min="0" value="${drugs.num}" required/></div>
        <div class="field"><label>供应商：</label><input name="supplyunit" type="text" value="${drugs.supplyunit}"/></div>
        <div class="field"><label>生产单位：</label><input name="productunit" type="text" value="${drugs.productunit}"/></div>
        <div class="field"><span class="error">${message}</span></div>
        <div class="field"><input class="btn" type="submit" value="保存"/></div>
        <div class="field"><a href="queryDrugsList" class="back-btn">返回列表</a></div>
    </form>
</div>
</body>
</html>
