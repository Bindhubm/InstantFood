package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpli.RestaurantDaoImplementation;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchrestaurant")
public class SearchRestaurantServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        String keyword =
                req.getParameter("keyword");

        RestaurantDaoImplementation dao =
                new RestaurantDaoImplementation();

        List<Restaurant> restaurants =
                dao.searchRestaurants(keyword);

        req.setAttribute(
                "allRestaurants",
                restaurants);

        RequestDispatcher rd =
                req.getRequestDispatcher(
                        "restaurant.jsp");

        rd.forward(req, resp);
    }
}