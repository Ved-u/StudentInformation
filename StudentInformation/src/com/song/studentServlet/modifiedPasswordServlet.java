package com.song.studentServlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.song.DB.DB;

public class modifiedPasswordServlet extends HttpServlet {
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
		String password1 = request.getParameter("password1");
		String password2 = request.getParameter("password2");
		String role = (String) session.getAttribute("role");
		DB db = new DB();
		if (role.equals("common")) {
			if (db.updateStudentPassword(password1, password2)) {
				request.setAttribute("updateMark", "密码修改成功!");
				// 跳转到显示主页面的servlet
				url = "studentMainPage.jsp";
			} else {
				request.setAttribute("updateMark", "密码修改失败!");
				url = "studentMainPage.jsp";
			}

		} else {
			if (db.updateAdminPassword(password1, password2)) {
				request.setAttribute("updateMark", "密码修改成功!");
				// 跳转到显示主页面的servlet
				url = "adminMainPage.jsp";
			} else {
				request.setAttribute("updateMark", "密码修改失败!");
				url = "adminMainPage.jsp";
			}
		}
		RequestDispatcher dispatcher = request.getRequestDispatcher(url);
		dispatcher.forward(request, response);
	}

}
