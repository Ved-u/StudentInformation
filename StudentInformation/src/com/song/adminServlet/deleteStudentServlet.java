package com.song.adminServlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.song.DB.DB;

public class deleteStudentServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		this.doPost(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.setContentType("text/html");
		response.setCharacterEncoding("gb2312");
		request.setCharacterEncoding("gb2312");
		String id = request.getParameter("username");
		HttpSession session = request.getSession();
		String url = "adminMainPage.jsp";
		int ID = 0;
		DB db = new DB();
		if (id != null && !id.equals("")) {
			ID = Integer.parseInt(id);
		}
		if (db.deleteStudent(ID)) {
			session.setAttribute("delMark", "É¾³ý³É¹¦!");
		} else {
			session.setAttribute("delMark", "É¾³ýÊ§°Ü!");
		}
		RequestDispatcher dispatcher = request.getRequestDispatcher(url);
		dispatcher.forward(request, response);
	}

}
