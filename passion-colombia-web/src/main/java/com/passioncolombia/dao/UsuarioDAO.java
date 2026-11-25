package com.passioncolombia.dao;

import com.passioncolombia.model.Usuario;
import java.sql.SQLException;

public interface UsuarioDAO {

    Usuario autenticar(String correo, String clave) throws SQLException;

}