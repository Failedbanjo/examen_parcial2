package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import services.LoginService;
import services.LoginServiceSessionImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

/**
 * autor: Jair Patiño
 * fecha: 21/11/2025
 */
@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        LoginService auth = new LoginServiceSessionImplement();
        Optional<String> usernameOptional = auth.getUsername(req);

        if (usernameOptional.isPresent()) {
            HttpSession session = req.getSession();
            Integer contador = (Integer) session.getAttribute("contador");
            if (contador == null) { contador = 1; } else { contador++; }
            session.setAttribute("contador", contador);

            resp.setContentType("text/html;charset=utf-8");
            try (PrintWriter out = resp.getWriter() ) {
                out.println("<!DOCTYPE html><html><head><meta charset=utf-8>");
                out.println("<title>Hola "+ usernameOptional.get() +"</title>");
                out.println("<link rel='stylesheet' href='" + req.getContextPath() + "/styles.css'></head><body>");
                out.println("<h1>Hola "+ usernameOptional.get() +" has iniciado sesión con éxito!</h1>");
                out.println("<p>Has iniciado sesión <span class='admin'>" + contador + "</span> veces.</p>");
                out.println("<div class='links'><p><a href='" + req.getContextPath() + "/index.html'>Volver</a></p>");
                out.println("<p><a href='" + req.getContextPath() + "/logout'>Cerrar Sesión</a></p></div></body></html>");
            }
        }else {
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        if(USERNAME.equals(username) && PASSWORD.equals(password)) {
            HttpSession session = req.getSession();
            session.setAttribute("username", username);
            resp.sendRedirect(req.getContextPath() + "/login.html");
        }else {
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED, "No autorizado");
        }
    }
}