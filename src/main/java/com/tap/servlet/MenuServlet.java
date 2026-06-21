package com.tap.servlet;

import java.io.IOException;
import jakarta.servlet.http.HttpSession;
import java.util.List;

import com.tap.daoimpli.MenuDaoImplementation;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

    	int restaurantId =
    	        Integer.parseInt(req.getParameter("restaurantId"));

    	HttpSession session =
    	        req.getSession();

    	session.setAttribute(
    	        "restaurantId",
    	        restaurantId);

    	MenuDaoImplementation dao =
    	        new MenuDaoImplementation();

        List<Menu> allMenu =
                dao.getMenuByRestaurantId(restaurantId);
        
            
        
        req.setAttribute("allMenu", allMenu);
        RequestDispatcher rd =
                req.getRequestDispatcher("menu.jsp");
        rd.forward(req, resp);


      
    }
}