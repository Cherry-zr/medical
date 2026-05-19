<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<option value="">请选择医生</option>
<c:forEach items="${doctors}" var="doctor">
    <option value="${doctor.docid}">${doctor.name}</option>
</c:forEach>