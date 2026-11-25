package com.passioncolombia.dao.impl;

import com.passioncolombia.config.Conexion;
import com.passioncolombia.dao.UsuarioDAO;
import com.passioncolombia.model.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAOImpl implements UsuarioDAO {

    @Override
    public Usuario autenticar(String correo, String clave) throws SQLException {

        String sql = "SELECT id_usuario, nombre, apellido, correo, clave, id_rol "
                   + "FROM usuario WHERE correo = ? AND clave = ?";

        try (Connection conexion = Conexion.obtenerConexion();
             PreparedStatement consulta = conexion.prepareStatement(sql)) {

            consulta.setString(1, correo);
            consulta.setString(2, clave);

            try (ResultSet resultado = consulta.executeQuery()) {

                if (resultado.next()) {

                    Usuario usuario = new Usuario();

                    usuario.setIdUsuario(resultado.getInt("id_usuario"));
                    usuario.setNombre(resultado.getString("nombre"));
                    usuario.setApellido(resultado.getString("apellido"));
                    usuario.setCorreo(resultado.getString("correo"));
                    usuario.setClave(resultado.getString("clave"));
                    usuario.setIdRol(resultado.getInt("id_rol"));

                    return usuario;
                }
            }
        }

        return null;
    }
}