 <%@ page language="java" import="java.util.*" pageEncoding="utf-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/TR/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
<!-- DW6 -->
<head>
<!-- Copyright 2005 Macromedia, Inc. All rights reserved. -->
<title>Home Page</title>
<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
<link rel="stylesheet" href="style/mm_travel2.css" type="text/css" />
<script language="JavaScript" type="text/javascript">
//--------------- LOCALIZEABLE GLOBALS ---------------
var d=new Date();
var monthname=new Array("January","February","March","April","May","June","July","August","September","October","November","December");
//Ensure correct for language. English is "January 1, 2004"
var TODAY = monthname[d.getMonth()] + " " + d.getDate() + ", " + d.getFullYear();
//---------------   END LOCALIZEABLE   ---------------
</script>
</head>
<body bgcolor="#ffffff">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  <tr bgcolor="#ffffff">
    <td width="382" colspan="3" rowspan="2"><img src="style/mm_travel_photo.jpg" alt="Header image" width="382" height="127" border="0" /></td>
    <td width="378" height="63" colspan="3" id="logo" valign="bottom" align="center" nowrap="nowrap">欢迎使用</td>
    <td width="100%">&nbsp;</td>
  </tr>

  <tr bgcolor="#ffffff">
    <td height="64" colspan="3" id="tagline" valign="top" align="center"><marquee direction="left" behavior="scroll" scrolldelay="300" loop="-1" style="overflow: hidden;">欢迎使用学生信息管理系统！！！</td>
	<td width="100%">&nbsp;</td>
  </tr>
  
  <tr>
    <td colspan="7" bgcolor="#ffffff"><img src="style/mm_spacer.gif" alt="" width="1" height="1" border="0" /></td>
  </tr>

  <tr bgcolor="#ffffff">
  	<td colspan="7" id="dateformat" height="25">&nbsp;&nbsp;&nbsp;&nbsp;你好:管理员!&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<script language="JavaScript" type="text/javascript">
      document.write(TODAY);</script>&nbsp;&nbsp;&nbsp;&nbsp;${sessionScope.addMark }&nbsp;&nbsp;&nbsp;${sessionScope.delMark }</td>
  </tr>
 <tr>
    <td colspan="7" bgcolor="#ffffff"><img src="style/mm_spacer.gif" alt="" width="1" height="1" border="0" /></td>
  </tr>

 <tr>
    <td width="165" valign="top" bgcolor="#ffffff">
	<table border="0" cellspacing="0" cellpadding="0" width="165" id="navigation">
        <tr>
          <td width="165">&nbsp;<br />
		 &nbsp;<br /></td>
        </tr>
        <tr>
          <td width="165"><a href="addStudent.jsp">添加学生信息</a></td>
        </tr>
        <tr>
          <td width="165"><a href="deleteStudent.jsp" class="navText">删除学生信息</a></td>
        </tr>
        <tr>
          <td width="165"><a href="modifyStudent.jsp" class="navText">修改学生信息</a></td>
        </tr>
        <tr>
          <td width="165"><a href="searchStudent.jsp" class="navText">查询学生信息</a></td>
        </tr>
        <tr>
          <td width="165"><a href="updateAdminPasswordMainPage.jsp" class="navText">修改密码</a></td>
        </tr>
        <tr>
          <td width="165"><a href="login.jsp" class="navText">退出</a></td>
        </tr>
        <tr>
          <td width="165"><a class="navText">${requestScope.updateMark}</td>
        </tr>
      </table>
 	 <br />
  	&nbsp;<br />
  	&nbsp;<br />
  	&nbsp;<br /></td>
    <td width="50"><img src="style/mm_spacer.gif" alt="" width="50" height="1" border="0" /></td>
    <td width="305" colspan="2" valign="top"><img src="style/mm_spacer.gif" alt="" width="305" height="1" border="0" /><br />
	&nbsp;<br />
	&nbsp;<br />
	<table border="0" cellspacing="0" cellpadding="0" width="305">
        <tr>
          <td class="pageName" align="center"><font color="#ffffff">沈航新闻</font></td>
		</tr>

		<tr>
          <td class="bodyText"><marquee direction="up" behavior="scroll" scrolldelay="300" loop="-1" style="padding: 200px 0pt;"><p>经学校研究决定：</p>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;鉴于课程设计的非必要性，故从下学期开始取消课程设计。</p>

		</td>
        </tr>
      </table>
	   <br />	  </td>
    <td width="50"><img src="mm_spacer.gif" alt="" width="50" height="1" border="0" /></td>
        <td width="190" valign="top"><br />
		&nbsp;<br />
		<table border="0" cellspacing="0" cellpadding="0" width="190">
			<tr>
			<td colspan="3" class="subHeader" align="center">NEW DESTINATIONS</td>
			</tr>

			<tr>
			<td width="40"><img src="style/mm_spacer.gif" alt="" width="40" height="1" border="0" /></td>
			<td width="110" id="sidebar" class="smallText"><br />
			<p><img src="style/mm_travel_photo1.jpg" alt="Image 1" width="110" height="110" vspace="6" border="0" /><br />
			Include a short description here.<br />
			<a href="javascript:;">Read more &gt;</a></p>

			<p><img src="style/mm_travel_photo2.jpg" alt="Image 2" width="110" height="110" vspace="6" border="0" /><br />
			Include a short description here.<br />
			<a href="javascript:;">Read more &gt;</a></p>
			 <br />
			&nbsp;<br />
			&nbsp;<br />			</td>
			<td width="40">&nbsp;</td>
			</tr>
		</table>	</td>
	<td width="100%">&nbsp;</td>
  </tr>
  <tr>
    <td width="165"><a href="javascript:;"></a>&nbsp;</td>
    <td width="50">&nbsp;</td>
    <td width="167">&nbsp;</td>
    <td width="138">&nbsp;</td>
    <td width="50">&nbsp;</td>
    <td width="190">&nbsp;</td>
	<td width="100%">&nbsp;</td>
  </tr>
</table>
</body>
</html>
