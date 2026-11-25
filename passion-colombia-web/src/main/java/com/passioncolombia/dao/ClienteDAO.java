package com.passioncolombia.dao;

import com.passioncolombia.model.Cliente;
import java.sql.SQLException;

public interface ClienteDAO {

    void registrar(Cliente cliente) throws SQLException;

}