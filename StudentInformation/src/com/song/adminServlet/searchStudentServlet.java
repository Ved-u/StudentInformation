package com.song.adminServlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.song.DB.DB;

public class searchStudentServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		this.doPost(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		request.setCharacterEncoding("gb2312");
		response.setCharacterEncoding("gb2312");
		HttpSession session = request.getSession();// 不能直接让session为null
		String url = "";
		String ID = (String) request.getParameter("username");// 不能用session.
																// getAttribute
																// ()
		String role = (String) session.getAttribute("role");
		DB db = new DB();
		int id = 0;
		List list = new ArrayList();
		if (ID != null && (!ID.equals(""))) {// 牢记转换条件;
			id = Integer.parseInt(ID);
		}
		if (role.equals("admin")) {
			list = db.searchStudent(id);
			request.setAttribute("list", list);
			url = "showStudent.jsp";
		}
		RequestDispatcher dispatcher = request.getRequestDispatcher(url);
		dispatcher.forward(request, response);
	}

}
