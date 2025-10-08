package main;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CurrencyServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        double amount = Double.parseDouble(request.getParameter("amount"));
        String from = request.getParameter("from_currency");
        String to = request.getParameter("to_currency");
        double converted = 0;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/currencydb", "root", "abc123"
            );
            PreparedStatement ps = con.prepareStatement(
                "SELECT rate FROM currency_rates WHERE from_currency=? AND to_currency=?"
            );
            ps.setString(1, from);
            ps.setString(2, to);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                double rate = rs.getDouble("rate");
                converted = amount * rate;
            }
            request.setAttribute("converted", converted);
            request.setAttribute("from", from);
            request.setAttribute("to", to);
            request.setAttribute("amount", amount);
            rs.close();
            ps.close();
            con.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
        RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
        rd.forward(request, response);
    }
}
