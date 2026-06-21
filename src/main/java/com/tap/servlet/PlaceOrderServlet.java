package com.tap.servlet;

import java.io.IOException;

import com.tap.daoimpli.OrderTableDaoImplimentation;
import com.tap.model.OrderTable;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.tap.model.User;
import jakarta.servlet.http.HttpSession;

@WebServlet("/placeorder")
public class PlaceOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String paymentMode =
                req.getParameter("paymentMode");

        double totalAmount =
                Double.parseDouble(
                        req.getParameter("grandTotal"));
        HttpSession session =
                req.getSession(false);
        int restaurantId =
                (Integer)session.getAttribute(
                        "restaurantId");

        if(session == null) {

            resp.sendRedirect(
                    req.getContextPath()
                    + "/login.html");

            return;
        }

        User user =
                (User)session.getAttribute(
                        "loggedInUser");

        if(user == null) {

            resp.sendRedirect(
                    req.getContextPath()
                    + "/login.html");

            return;
        }

        int userId =
                user.getUserId();

        OrderTable order =
                new OrderTable(
                        userId,
                        restaurantId,
                        totalAmount,
                        "Placed",
                        paymentMode);

        OrderTableDaoImplimentation dao =
                new OrderTableDaoImplimentation();

        dao.addOrder(order);

        resp.sendRedirect("ordersuccess.jsp");
    }
}