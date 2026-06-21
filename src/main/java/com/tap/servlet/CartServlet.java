package com.tap.servlet;

import java.io.IOException;

import com.tap.daoimpli.CartItemDaoImplimentation;
import com.tap.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        int menuId =
                Integer.parseInt(req.getParameter("menuId"));

        double price =
                Double.parseDouble(req.getParameter("price"));

        int restaurantId =
                Integer.parseInt(
                req.getParameter("restaurantId"));
        
        String action =
                req.getParameter("action");

        CartItemDaoImplimentation dao =
                new CartItemDaoImplimentation();

        CartItem existingItem =
                dao.getCartItemByMenuId(1, menuId);

        if("plus".equals(action)) {

            existingItem.setQuantity(
                    existingItem.getQuantity() + 1);

            existingItem.setTotalPrice(
                    existingItem.getQuantity() * price);

            dao.updateCartItem(existingItem);
        }

        else if("minus".equals(action)) {

            int qty =
                    existingItem.getQuantity() - 1;

            if(qty <= 0) {

                dao.deleteCartItem(
                        existingItem.getCartItemId());
            }
            else {

                existingItem.setQuantity(qty);

                existingItem.setTotalPrice(
                        qty * price);

                dao.updateCartItem(existingItem);
            }
        }

        else if("add".equals(action)) {

            if(existingItem == null) {

                CartItem item =
                        new CartItem(
                                1,
                                menuId,
                                1,
                                price);

                dao.addCartItem(item);
            }
        }
        resp.sendRedirect(
                "menu?restaurantId="
                + restaurantId);
    }
}