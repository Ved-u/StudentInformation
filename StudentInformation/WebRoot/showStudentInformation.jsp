<%@ page language="java" import="java.util.*,com.song.DB.*" pageEncoding="gb2312" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>学生信息系统</title>
<link href="style/css/front.css" rel="stylesheet" type="text/css" />
<link href="style/css/admin.css" rel="stylesheet" type="text/css" />
<link href="style/css/theme.css" rel="stylesheet" type="text/css" />
</head>

<body>

<div class="body-box">
<div class="rhead">
	<div class="rpos">当前位置： 学生信息 列表</div>
	<div align="right"><th>返回</th><td class="pn-lopt"><a href="studentMainPage.jsp"  class="pn-loperator">首页</a></td></div>
	<div class="clear"></div>
</div>


<table class="pn-ltable" width="100%" cellspacing="1" cellpadding="0" border="0">
<thead class="pn-lthead">
<tr>
	<th width="20px"></th>
	<th>学号</th>
	<th>姓名</th>
	<th>性别</th>
	<th>年龄</th>
	<th>密码</th>
	<th>专业</th>
	<th>联系电话</th>
	<th>邮箱</th>
	<th>出生日期</th>
</tr>
</thead>
<tbody class="pn-ltbody">
<c:forEach items="${requestScope.list}" var="cou">
<tr onmouseover="Pn.LTable.lineOver(this);" onmouseout="Pn.LTable.lineOut(this);" onclick="Pn.LTable.lineSelect(this);">
	<td></td>
	<td>${cou.sno}</td>
	<td>${cou.name}</td>
	<td>${cou.sex}</td>
	<td>${cou.age}</td>
	<td>${cou.password}</td>
	<td>${cou.major}</td>
	<td>${cou.tel}</td>
	<td>${cou.email}</td>
	<td>${cou.birthday}</td>
</tr>
</c:forEach>
</tbody>
</table>
</div>
</body>
</html>
