package com.tap.servlet;

import java.io.IOException;

import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.tap.daoimpli.RestaurantDaoImplementation;
import com.tap.model.Restaurant;

@WebServlet("/restaurants")
public class RestaurantServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        RestaurantDaoImplementation dao =
                new RestaurantDaoImplementation();

        List<Restaurant> allRestaurants = dao.getAllRestaurant();

        for(Restaurant restaurant : allRestaurants) {
            System.out.println(restaurant);
        }

        req.setAttribute("allRestaurants", allRestaurants);
        RequestDispatcher rd = req.getRequestDispatcher("restaurant.jsp");
        rd.forward(req, resp);
        
    }
}