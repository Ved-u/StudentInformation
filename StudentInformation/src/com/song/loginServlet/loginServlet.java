package com.song.loginServlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.song.DB.DB;

public class loginServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		this.doPost(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		response.setContentType("text/html");
		request.setCharacterEncoding("gb2312");
		response.setCharacterEncoding("gb2312");
		String url = "";
		String ID = request.getParameter("username");
		String password = request.getParameter("password");
		String role = request.getParameter("role");
		session.setAttribute("role", role);//
		String checkCode = request.getParameter("checkCode");
		String code = (String) session.getAttribute("check_code");
		DB db = new DB();
		int id = 0;
		if (ID != null && (!ID.equals(""))) {// 牢记转换条件;
			id = Integer.parseInt(ID);
		}
		if (code.equals(checkCode)) {
			if (role.equals("common")) {
				if (db.login(id, password)) {
					session.setAttribute("username", ID);
					// 把正确的用户名放在cookie中
					Cookie c = new Cookie("username", ID);
					c.setMaxAge(60 * 60 * 24);
					response.addCookie(c);
					// 跳转到主页面
					url = "studentMainPage.jsp";
				} else {
					request.setAttribute("loginError", "用户名或密码有误!");
					// url="login.jsp";
				}
			} else if (role.equals("admin")) {
				if (db.adminLogin(id, password)) {
					session.setAttribute("username", ID);
					// 把正确的用户名放在cookie中
					Cookie c = new Cookie("username", ID);
					c.setMaxAge(60 * 60 * 24);
					response.addCookie(c);
					// 跳转到显示主页面的servlet
					url = "adminMainPage.jsp";
				} else {
					request.setAttribute("loginError", "用户名或密码有误!");
					url = "login.jsp";
				}
			}
		} else {
			request.setAttribute("loginError", "验证码有误!");
			url = "login.jsp";
		}
		RequestDispatcher dispatcher = request.getRequestDispatcher(url);
		dispatcher.forward(request, response);
	}

}
