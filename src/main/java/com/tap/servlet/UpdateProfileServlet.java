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

@WebServlet("/updateprofile")
public class UpdateProfileServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session =
                req.getSession();

        User user =
                (User)session.getAttribute(
                        "loggedInUser");

        user.setUserName(
                req.getParameter("username"));

        user.setEmail(
                req.getParameter("email"));

        user.setAdress(
                req.getParameter("address"));

        UserDaoImplementation dao =
                new UserDaoImplementation();

        dao.updateUser(user);

        session.setAttribute(
                "loggedInUser",
                user);

        resp.sendRedirect("profile");
    }
}