package com.example.firstapp.dao;

import java.sql.SQLException;
import java.util.List;

/**
 * Interface para definição de operações CRUD (Create, Read, Update, Delete) em entidades.
 */
public interface Dao<T> {

    void inserir(T entidade) throws SQLException;

    void atualizar(T entidade) throws SQLException;

    void excluir(int id) throws SQLException;

    List<T> listar() throws SQLException;
}
