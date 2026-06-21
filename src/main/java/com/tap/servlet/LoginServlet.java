package com.tap.servlet;

import java.io.IOException;

import com.tap.daoimpli.UserDaoImplementation;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String username =
                req.getParameter("username");

        String password =
                req.getParameter("password");

        UserDaoImplementation dao =
                new UserDaoImplementation();

        User user =
                dao.validateUser(
                        username,
                        password);

        if(user != null) {

            HttpSession session =
                    req.getSession();

            session.setAttribute(
                    "loggedInUser",
                    user);

            resp.sendRedirect(
                    req.getContextPath()
                    + "/restaurants");
        }
        else {

            resp.sendRedirect(
                    req.getContextPath()
                    + "/login.html");
        }
    }
}