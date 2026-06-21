package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.daoimpli.MenuDaoImplementation;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/searchmenu")
public class SearchMenuServlet
        extends HttpServlet {

    protected void doGet(
            HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException,
            IOException {

        int restaurantId =
                Integer.parseInt(
                        req.getParameter(
                                "restaurantId"));

        String keyword =
                req.getParameter(
                        "keyword");

        MenuDaoImplementation dao =
                new MenuDaoImplementation();

        List<Menu> allMenu =
                dao.searchMenuItems(
                        restaurantId,
                        keyword);

        req.setAttribute(
                "allMenu",
                allMenu);

        RequestDispatcher rd =
                req.getRequestDispatcher(
                        "menu.jsp");

        rd.forward(req, resp);
    }
}