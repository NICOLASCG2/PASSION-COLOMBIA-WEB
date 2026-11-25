package com.passioncolombia.servlet;

import com.passioncolombia.dao.impl.UsuarioDAOImpl;
import com.passioncolombia.model.Usuario;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String correo = request.getParameter("correo");
        String clave = request.getParameter("clave");

        if (correo == null || clave == null
                || correo.trim().isEmpty() || clave.trim().isEmpty()) {

            request.setAttribute("error", "Ingresa tu correo y contraseña.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        try {
            UsuarioDAOImpl usuarioDAO = new UsuarioDAOImpl();
            Usuario usuario = usuarioDAO.autenticar(correo.trim(), clave);

            if (usuario != null) {

                HttpSession sesion = request.getSession();
                sesion.setAttribute("idUsuario", usuario.getIdUsuario());
                sesion.setAttribute("nombreUsuario", usuario.getNombre());

                response.sendRedirect(request.getContextPath() + "/clientes");

            } else {
                request.setAttribute("error", "Correo o contraseña incorrectos.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }

        } catch (SQLException e) {
            throw new ServletException("Error al consultar el usuario.", e);
        }
    }
}