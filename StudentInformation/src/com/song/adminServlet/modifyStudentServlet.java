package com.song.adminServlet;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.song.DB.DB;
import com.song.model.Student;

public class modifyStudentServlet extends HttpServlet {
	public void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		this.doPost(request, response);
	}

	public void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		response.setCharacterEncoding("gb2312");
		request.setCharacterEncoding("gb2312");
		HttpSession session = request.getSession();
		String id = (String) request.getParameter("username");
		String name = (String) request.getParameter("name");
		String password = (String) request.getParameter("password");
		String age = (String) request.getParameter("age");
		String sex = (String) request.getParameter("sex");
		String major = (String) request.getParameter("major");
		String tel = (String) request.getParameter("tel");
		String email = (String) request.getParameter("email");
		String birthday = (String) request.getParameter("birthday");
		String url = "";
		int ID = 0;
		DB db = new DB();
		Student stu = new Student();
		if (id != null && (!id.equals(""))) {
			ID = Integer.parseInt(id);
		}
		stu.setSno(ID);
		stu.setBirthday(birthday);
		stu.setEmail(email);
		stu.setMajor(major);
		stu.setAge(age);
		stu.setName(name);
		stu.setSex(sex);
		stu.setTel(tel);
		if (db.modifyStudent(stu, ID)) {
			session.setAttribute("addMark", "修改成功!");
			url = "adminMainPage.jsp";
		} else {
			session.setAttribute("addMark", "修改失败!");
			url = "adminMainPage.jsp";
		}
		RequestDispatcher dispatcher = request.getRequestDispatcher(url);
		dispatcher.forward(request, response);
	}

	public boolean IsEmpty(String str) {
		boolean flag = false;
		if (str == null || str.equals("")) {
			flag = true;
		}
		return flag;
	}

}
