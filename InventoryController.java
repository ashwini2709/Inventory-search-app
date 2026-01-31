package com.inventory.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.inventory.dao.InventoryDAO;
import com.inventory.model.InventoryForm;

@WebServlet("/search")
public class InventoryController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private InventoryDAO inventoryDAO = new InventoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String q = req.getParameter("q");
        String category = req.getParameter("category");
        Double minPrice = null, maxPrice = null;

        try {
            if (req.getParameter("minPrice") != null && !req.getParameter("minPrice").isEmpty()) {
                minPrice = Double.valueOf(req.getParameter("minPrice"));
            }
            if (req.getParameter("maxPrice") != null && !req.getParameter("maxPrice").isEmpty()) {
                maxPrice = Double.valueOf(req.getParameter("maxPrice"));
            }
        } catch (NumberFormatException e) {
            // Invalid price values ignored gracefully
        }

        List<InventoryForm> inventoryList =
                inventoryDAO.searchInventory(q, category, minPrice, maxPrice);

        req.setAttribute("inventoryList", inventoryList);
        req.getRequestDispatcher("/jsp/inventorySearch.jsp").forward(req, resp);
    }
}
