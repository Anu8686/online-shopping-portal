package com.newservlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.furni.pojo.userinfo;
import com.furnipojo.dao.furnipojodao;
import furnipojodaoimpl.java.furnipojodaoimpl;

@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String username = request.getParameter("username");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
		String phone = request.getParameter("phone");
		String address = request.getParameter("address");

		userinfo user = new userinfo();
		user.setUsername(username);
		user.setEmail(email);
		user.setPassword(password);
		user.setPhone(phone);
		user.setAddress(address);

		furnipojodao dao = new furnipojodaoimpl();

		HttpSession session = request.getSession();

		// Check username
		if (((furnipojodaoimpl) dao).isUsernameExists(username)) {
			session.setAttribute("msg", "<p style='color:red;'>Username is already taken. Please choose another.</p>");
			response.sendRedirect("registration.jsp");
			return;
		}

		// Check email
		if (((furnipojodaoimpl) dao).isEmailExists(email)) {
			session.setAttribute("msg", "<p style='color:red;'>Email is already registered. Try login or reset password.</p>");
			response.sendRedirect("registration.jsp");
			return;
		}

		// If both passes now proceed with inserting
		boolean status = dao.addUser(user);
		if (status) {
			session.setAttribute("msg", "<p style='color:green;'>Registration successful. Please login.</p>");
			response.sendRedirect("login.jsp");
		} else {
			session.setAttribute("msg", "<p style='color:red;'>Registration failed. Try again.</p>");
			response.sendRedirect("registration.jsp");
		}
	}
}
