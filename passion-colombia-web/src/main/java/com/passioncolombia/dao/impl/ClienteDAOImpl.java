package com.passioncolombia.dao.impl;

import com.passioncolombia.config.Conexion;
import com.passioncolombia.dao.ClienteDAO;
import com.passioncolombia.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public void registrar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO cliente "
                + "(nombre, apellido, celular, correo, interes, id_usuario_captura) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, cliente.getNombre());
            consulta.setString(2, cliente.getApellido());
            consulta.setString(3, cliente.getCelular());
            consulta.setString(4, cliente.getCorreo());
            consulta.setString(5, cliente.getInteres());
            consulta.setInt(6, cliente.getIdUsuarioCaptura());

            consulta.executeUpdate();
        }
    }
}