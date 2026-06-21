package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpli.RestaurantDaoImplementation;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/filterrestaurant")
public class FilterRestaurantServlet
        extends HttpServlet {

    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException,
            IOException {

        String cuisine =
                req.getParameter("cuisine");

        RestaurantDaoImplementation dao =
                new RestaurantDaoImplementation();

        List<Restaurant> allRestaurants =
                dao.getRestaurantsByCuisine(
                        cuisine);

        req.setAttribute(
                "allRestaurants",
                allRestaurants);

        RequestDispatcher rd =
                req.getRequestDispatcher(
                        "restaurant.jsp");

        rd.forward(req, resp);
    }
}