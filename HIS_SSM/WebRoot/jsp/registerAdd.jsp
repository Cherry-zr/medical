<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE HTML>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8"/>
<title>新增挂号</title>
<script src="http://code.jquery.com/jquery-3.6.0.min.js"></script>
<script type="text/javascript">
$(function() {
    $("#departid").change(function() {
        var departid = $(this).val();
        $.get("getDoctorsByDept?departid=" + departid, function(data) {
            $("#docid").html(data);
        });
    });
});
</script>
<style>
body { font-family: Arial, sans-serif; }
.pageTitle { font-size: 18px; font-weight: bold; margin-bottom: 20px; }
.field { margin-bottom: 15px; }
.field label { display: inline-block; width: 100px; text-align: right; margin-right: 10px; }
.field input, .field select { padding: 5px; width: 200px; }
.field .btn { width: 218px; background: #2E86DE; color: white; border: none; cursor: pointer; padding: 8px; }
.error { color: red; font-size: 12px; }
</style>
</head>
<body>
<div id="contentWrap">
    <div class="pageTitle">新增挂号</div>
    <form action="add" method="post">
        <div class="field"><label>会员ID：</label><input name="memberid" type="text" required/></div>
        <div class="field"><label>科室：</label>
            <select id="departid" name="departid">
                <option value="">请选择科室</option>
                <c:forEach items="${deptList}" var="dept">
                    <option value="${dept.departid}">${dept.name}</option>
                </c:forEach>
            </select>
        </div>
        <div class="field"><label>医生：</label>
            <select id="docid" name="docid">
                <option value="">请先选择科室</option>
            </select>
        </div>
        <div class="field"><span class="error">${message}</span></div>
        <div class="field"><input class="btn" type="submit" value="挂号"/></div>
    </form>
</div>
</body>
</html>