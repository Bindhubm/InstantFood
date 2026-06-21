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

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {
    	
        System.out.println("Checkout Servlet Called");


    	CartItemDaoImplimentation dao =
    			new CartItemDaoImplimentation();

    			List<CartItem> allCartItems =
    			dao.getAllCartItem();

    			req.setAttribute(
    			        "allCartItems",
    			        allCartItems);

    			RequestDispatcher rd =
    			req.getRequestDispatcher(
    			        "checkout.jsp");

    			rd.forward(req,resp);
    }
}