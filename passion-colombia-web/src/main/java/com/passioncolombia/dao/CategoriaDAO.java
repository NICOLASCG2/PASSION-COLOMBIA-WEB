package com.passioncolombia.dao;

import com.passioncolombia.model.Categoria;
import java.sql.SQLException;
import java.util.List;

public interface CategoriaDAO {

    List<Categoria> listar() throws SQLException;

    void registrar(Categoria categoria) throws SQLException;

    void actualizar(Categoria categoria) throws SQLException;

    void desactivar(int id) throws SQLException;
}