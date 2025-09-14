package com.song.DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.song.model.Student;

public class DB
{
	public DB()
	{
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	public Connection getConnection()
	{
		Connection con=null;
		try {
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentInformation","root","123");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
	public boolean login(int id,String password)
	{
		boolean flag=false;
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		String sql="select password from Student where sno=?";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setInt(1,id);
			rs=ps.executeQuery();
			while(rs.next())
			{//一定要判断密码是否正确,否则不输入密码也能进入主页面；
				if(password.equals(rs.getString("password")))
				{
					flag=true;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				rs.close();
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return flag;
	}
	
	public boolean adminLogin(int id,String password)
	{
		boolean flag=false;
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		String sql="select password from admin where id=?";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setInt(1,id);
			rs=ps.executeQuery();
			while(rs.next())
			{//一定要判断密码是否正确,否则不输入密码也能进入主页面；
				if(password.equals(rs.getString("password")))
				{
					flag=true;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				rs.close();
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return flag;
	}
	public boolean updateStudentPassword(String password1,String password2)
	{
		boolean flag=false;
		Connection con=null;
		PreparedStatement ps=null;
		String sql="update Student set password=? where password=?";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setString(1,password2);
			ps.setString(2,password1);
			int temp=ps.executeUpdate();
			if(temp>0)
			{
				flag=true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return flag;
	}
	
	public boolean updateAdminPassword(String password1,String password2)
	{
		boolean flag=false;
		Connection con=null;
		PreparedStatement ps=null;
		String sql="update admin set password=? where password=?";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setString(1,password2);
			ps.setString(2,password1);
			int temp=ps.executeUpdate();
			if(temp>0)
			{
				flag=true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return flag;
	}
	
	public List searchStudentInformation(int id)
	{
		List list=new ArrayList();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		String sql="select * from student where sno=?";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setInt(1,id);
			rs=ps.executeQuery();
			while(rs.next())
			{
				Student stu=new Student();
				stu.setBirthday(rs.getString("birthday"));
				stu.setEmail(rs.getString("email"));
				stu.setMajor(rs.getString("major"));
				stu.setPassword(rs.getString("password"));
				stu.setAge(rs.getString("age"));
				stu.setName(rs.getString("name"));
				stu.setSno(rs.getInt("sno"));
				stu.setSex(rs.getString("sex"));
				stu.setTel(rs.getString("tel"));
				list.add(stu);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				rs.close();
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return list;
	}
	
	
	public boolean addStudent(Student stu)
	{
		boolean flag=false;
		Connection con=null;
		PreparedStatement ps=null;
		String sql="insert into Student values(?,?,?,?,?,?,?,?,?)";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setInt(1,stu.getSno());
			ps.setString(2,stu.getName());
			ps.setString(3, stu.getSex());
			ps.setString(4, stu.getAge());
			ps.setString(5, stu.getPassword());
			ps.setString(6, stu.getMajor());
			ps.setString(7,stu.getTel());
			ps.setString(8, stu.getEmail());
			ps.setString(9, stu.getBirthday());
			int temp=ps.executeUpdate();
			if(temp>0)
			{
				flag=true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return flag;
		
	}
	public boolean modifyStudent(Student stu,int sno)
	{
		boolean flag=false;
		Connection con=null;
		PreparedStatement ps=null;
		String sql="update Student set name=?,sex=?,age=?,password=?,major=?,tel=?,email=?,birthday=? where sno=?";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setString(1,stu.getName());
			ps.setString(2, stu.getSex());
			ps.setString(3, stu.getAge());
			ps.setString(4, stu.getPassword());
			ps.setString(5, stu.getMajor());
			ps.setString(6,stu.getTel());
			ps.setString(7, stu.getEmail());
			ps.setString(8, stu.getBirthday());
			ps.setInt(9,sno);
			int temp=ps.executeUpdate();
			if(temp>0)
			{
				flag=true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return flag;
		
	}
	public boolean deleteStudent(int id)
	{
		boolean flag=false;
		Connection con=null;
		PreparedStatement ps=null;
		String sql="delete from Student where sno=?";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setInt(1,id);
			int temp=ps.executeUpdate();
			if(temp>0)
			{
				flag=true;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return flag;
	}
	public List searchStudent(int id)
	{
		List list=new ArrayList();
		Connection con=null;
		PreparedStatement ps=null;
		ResultSet rs=null;
		String sql="select * from student where sno=?";
		try {
			con=this.getConnection();
			ps=con.prepareStatement(sql);
			ps.setInt(1,id);
			rs=ps.executeQuery();
			while(rs.next())
			{
				Student stu=new Student();
				stu.setBirthday(rs.getString("birthday"));
				stu.setEmail(rs.getString("email"));
				stu.setMajor(rs.getString("major"));
				stu.setPassword(rs.getString("password"));
				stu.setAge(rs.getString("age"));
				stu.setName(rs.getString("name"));
				stu.setSno(rs.getInt("sno"));
				stu.setSex(rs.getString("sex"));
				stu.setTel(rs.getString("tel"));
				list.add(stu);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally
		{
			try {
				rs.close();
				ps.close();
				con.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return list;
	}

}
