<%@ page language="java" import="java.util.*" pageEncoding="gb2312"%>
<%
String path = request.getContextPath();
String basePath = request.getScheme()+"://"+request.getServerName()+":"+request.getServerPort()+path+"/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
  <head>
    <base href="<%=basePath%>">
    
    <title>My JSP 'register.jsp' starting page</title>
    
	<meta http-equiv="pragma" content="no-cache">
	<meta http-equiv="cache-control" content="no-cache">
	<meta http-equiv="expires" content="0">    
	<meta http-equiv="keywords" content="keyword1,keyword2,keyword3">
	<meta http-equiv="description" content="This is my page">
	<!--
	<link rel="stylesheet" type="text/css" href="styles.css">
	-->

  </head>
  
  <body align="center">
    <form action="addStudentServlet" method="post">
      <table border="0">
        <tr>
          <TH>&nbsp;学号<input type="text" name="username" value="" size="15" maxlength="8">
		<TR>
		  <TH><font color="ff0000">*</font>密码<input type="password" name="password" size="15" maxlength="8">
         
        <tr>
          <TH>性别&nbsp;&nbsp;&nbsp;<input type="radio" name="sex" value="man" size="15" maxlength="8" checked>男
          <input type="radio" name="sex" value="women" size="15" maxlength="8">女
          <tr>
          <td>&nbsp;姓名<input type="text" name="name" value="" size="15" maxlength="8">
        <tr>
          <td>&nbsp;年龄<input type="text" name="age" value="" size="15" maxlength="8">

         <tr>
          <td>&nbsp;专业<input type="text" name="major" value="" size="15" maxlength="8">

         <tr>
          <td>&nbsp;电话<input type="text" name="tel" value="" size="15" maxlength="8">

         <tr>
          <td>&nbsp;邮箱<input type="text" name="email" value="" size="15" maxlength="8"> 

         <tr>
          <td>&nbsp;生日<input type="text" name="birthday" value="" size="15" maxlength="8">

        <tr>
          <td colspan="2" align="center"><input type="submit" value="添加"/></td>
      </table>
    </form>
  </body>
</html>
