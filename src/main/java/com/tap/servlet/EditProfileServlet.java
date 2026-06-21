package com.tap.servlet;


import java.io.IOException;

import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/editprofile")
public class EditProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session =
                req.getSession(false);

        User user =
                (User)session.getAttribute(
                        "loggedInUser");

        req.setAttribute("user", user);

        RequestDispatcher rd =
                req.getRequestDispatcher(
                        "editprofile.jsp");

        rd.forward(req, resp);
    }
}