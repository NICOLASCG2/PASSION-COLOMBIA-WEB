package com.passioncolombia.servlet;

import com.passioncolombia.model.Cliente;
import com.passioncolombia.dao.impl.ClienteDAOImpl;

import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/clientes")
public class ClienteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String celular = request.getParameter("celular");
        String correo = request.getParameter("correo");
        String interes = request.getParameter("interes");

        nombre = (nombre == null) ? "" : nombre.trim();
        apellido = (apellido == null) ? "" : apellido.trim();
        celular = (celular == null) ? "" : celular.trim();
        correo = (correo == null) ? "" : correo.trim();
        interes = (interes == null) ? "" : interes.trim();

        if (nombre.isEmpty() || apellido.isEmpty() || celular.isEmpty()) {
            request.setAttribute("error", "Nombre, apellido y celular son obligatorios.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        HttpSession sesion = request.getSession(false);

        if (sesion == null || sesion.getAttribute("idUsuario") == null) {
            request.setAttribute("error", "No hay un usuario autenticado para registrar el cliente.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }

        int idUsuario = (Integer) sesion.getAttribute("idUsuario");

        Cliente cliente = new Cliente();
        cliente.setNombre(nombre);
        cliente.setApellido(apellido);
        cliente.setCelular(celular);
        cliente.setCorreo(correo);
        cliente.setInteres(interes);
        cliente.setIdUsuarioCaptura(idUsuario);

        try {
            ClienteDAOImpl clienteDAO = new ClienteDAOImpl();
            clienteDAO.registrar(cliente);

            request.setAttribute("nombre", nombre);
request.setAttribute("apellido", apellido);
request.setAttribute("celular", celular);
request.setAttribute("correo", correo);
request.setAttribute("interes", interes);
request.setAttribute("mensaje", "Cliente registrado correctamente.");

request.getRequestDispatcher("/resultado.jsp").forward(request, response);

        } catch (SQLException e) {
            request.setAttribute("error", "No fue posible registrar el cliente en la base de datos.");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }
}