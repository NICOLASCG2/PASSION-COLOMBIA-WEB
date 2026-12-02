package com.passioncolombia.repository;

import com.passioncolombia.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repositorio para las operaciones de base de datos de Cliente.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Integer> {

    Optional<Cliente> findByCelular(String celular);
}