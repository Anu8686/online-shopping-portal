package com.newservlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.furni.pojo.userinfo;
import com.furnipojo.dao.furnipojodao;
import furnipojodaoimpl.java.furnipojodaoimpl;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String credential = request.getParameter("username");
		String password = request.getParameter("password");

		furnipojodao dao = new furnipojodaoimpl();
		userinfo user = dao.getUserByLoginCredential(credential, password);

		HttpSession session = request.getSession();

		if (user != null) {
			session.setAttribute("user", user);
			session.setAttribute("msg", "<p style='color:green;'>Welcome, " + user.getUsername() + "!</p>");
			response.sendRedirect("index.jsp");
		} else {
			session.setAttribute("msg", "<p style='color:red;'>Invalid username or password.</p>");
			response.sendRedirect("login.jsp");
		}
	}
}
