package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpli.CartItemDaoImplimentation;
import com.tap.model.CartItem;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewcart")
public class CartItemServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        CartItemDaoImplimentation dao =
                new CartItemDaoImplimentation();

        List<CartItem> allCartItems =
                dao.getAllCartItem();

        req.setAttribute("allCartItems", allCartItems);

        RequestDispatcher rd =
                req.getRequestDispatcher("/cartItem.jsp");

        rd.forward(req, resp);
    }
}