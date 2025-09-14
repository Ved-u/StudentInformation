  <%@ page language="java" import="java.util.*" pageEncoding="gb2312"%>
<html>
   <body >
     <form action="loginServlet" method="post"> 		
			<TABLE ALIGN="CENTER" CELLPADDING=0 CELLSPACING=0>
			    <TR><TH><font color="ff0000">*</font>用户名<input type="text" name="username" value="" size="15" maxlength="8">
				 <TR><TH><font color="ff0000">*</font>密&nbsp;&nbsp;码<input type="password" name="password" size="15" maxlength="8">
				<TR size="15" maxlength="8"><TH>登录身份
                    <select name="role">
                      <option value="admin"size="15" maxlength="8">管理员
                      <option value="common" size="15" maxlength="8" checked>普通用户
                    </select>
			    <TR size="15" maxlength="8"><TH><font color="ff0000">*</font>验证码<input type="text" name="checkCode"  size="10" maxlength="8"><img src="CheckCodeServlet1" />
				<TR><TH><input type="submit" value="登录">${requestScope.loginError}
           </TABLE>
   </form>
  </body>
</html>
