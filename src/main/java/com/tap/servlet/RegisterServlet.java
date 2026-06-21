package com.tap.servlet;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.daoimpli.UserDaoImplementation;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String username =
                req.getParameter("username");

        String email =
                req.getParameter("email");

        String password =
                req.getParameter("password");

        String address =
                req.getParameter("address");

        String role = "Customer";

        System.out.println(username);
        System.out.println(email);
        System.out.println(password);
        System.out.println(address);

        String hashedPassword =
                BCrypt.hashpw(password,
                        BCrypt.gensalt(12));

        User user =
                new User(
                        username,
                        hashedPassword,
                        email,
                        address,
                        role);

        UserDaoImplementation dao =
                new UserDaoImplementation();

        int result =
                dao.addUser(user);

        if(result == 1) {

            System.out.println("User Registered Successfully");

            resp.sendRedirect("login.html");

        } else {

            System.out.println("Registration Failed");

            resp.sendRedirect("register.html");
        }
    }
}