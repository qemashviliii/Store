package org.example;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.*;
import java.util.Collection;

public class dServlet extends HttpServlet {
    private String message;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        String path = req.getRequestURI();
        if (path.equalsIgnoreCase("/data")) {
            Collection<Item> items = database.getAll();
            if (items.isEmpty()) {
                message = "There are no Items";
            } else {
                StringBuilder stringBuilder = new StringBuilder();

                for (Item item : items) {
                    stringBuilder.append("ID: ").append(item.getId()).append("<br>");
                    stringBuilder.append("name: ").append(item.getName()).append("<br>");
                    stringBuilder.append("price: ").append(item.getPrice()).append("<br>");
                    stringBuilder.append("quantity: ").append(item.getQuantity()).append("<br>");
                }

                message = stringBuilder.toString();
            }
            message += """
        <h2>Add Item</h2>
        <form action="/data" method="post">
            ID: <input type="text" name="id"><br>
            Name: <input type="text" name="name"><br>
            Price: <input type="number" step="0.01" name="price"><br>
            Quantity: <input type="number" name="quantity"><br>
            <button type="submit">Add Item</button>
        </form>
        """;

        } else if (path.startsWith("/data/")) {

            String a = "/data/";
            String id = path.substring(a.length());

            Item item = database.getOne(id);

            if (item == null) {
                message = "item not found";
            } else {
                message = """
                        ID: %s <br>
                        Name: %s <br>
                        Price: %s <br>
                        Quantity: %s
                        """.formatted(
                        item.getId(),
                        item.getName(),
                        item.getPrice(),
                        item.getQuantity());
            }
        }
        out.println("<h1>" + message + "</h1>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        String path = req.getRequestURI();
        if (path.startsWith("/data")) {
            String id = req.getParameter("id");
            String name = req.getParameter("name");
            String price = req.getParameter("price");
            String quantity = req.getParameter("quantity");

                int price1 = Integer.parseInt(price);
                int quantity1 = Integer.parseInt(quantity);
                Item item = new Item(id, name, price1, quantity1);
                database.add(item);
                message = "item added";



        } else {
            message = "Wrong Link!";

        }
        out.println("<h1>" + message + "</h1>");
        out.println("</body></html>");

    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        String path = req.getRequestURI();
        if (path.equalsIgnoreCase("/data/")) {
            String a = "/data/";
            String id = path.substring(a.length());
            Item item = database.getOne(id);
            if (item == null) {
                message = "Couldn't find item";
            } else {
                String price = req.getParameter("price");
                String quantity = req.getParameter("quantity");

                if (price != null) {
                    item.setPrice(Integer.parseInt(price));
                }
                if (quantity != null) {
                    item.setQuantity(Integer.parseInt(quantity));
                }
                message = "item was updated";
            }

        } else {
            message = "Wrong Link";
        }
        out.println("<h1>" + message + "</h1>");
        out.println("</body></html>");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html><body>");
        String path = req.getRequestURI();
        if (path.startsWith("/data/")) {

            String a = "/data/";
            String id = path.substring(a.length());
            Item item = database.getOne(id);
          if(item == null){
              message = "item was not found";
          }else {
              database.delete(id);
              message = "item has been deleted";
          }
        }else{
            message = "Wrong link!";
        }
        out.println("<h1>" + message + "</h1>");
        out.println("</body></html>");
    }
}
