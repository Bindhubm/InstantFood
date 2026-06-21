package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpli.OrderTableDaoImplimentation;
import com.tap.model.OrderTable;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session =
                req.getSession(false);

        if(session == null) {

            resp.sendRedirect(
                    req.getContextPath()
                    + "/login.html");

            return;
        }

        User user =
                (User) session.getAttribute(
                        "loggedInUser");

        if(user == null) {

            resp.sendRedirect(
                    req.getContextPath()
                    + "/login.html");

            return;
        }

        req.setAttribute("user", user);

        OrderTableDaoImplimentation orderDao =
                new OrderTableDaoImplimentation();

        List<OrderTable> orders =
                orderDao.getOrdersByUserId(
                        user.getUserId());
        req.setAttribute(
                "orders",
                orders);
        RequestDispatcher rd =
                req.getRequestDispatcher(
                        "profile.jsp");

        rd.forward(req, resp);
    }
}