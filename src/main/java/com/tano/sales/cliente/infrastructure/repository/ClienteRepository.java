package com.tano.sales.cliente.infrastructure.repository;

import com.tano.sales.cliente.infrastructure.entity.Cliente;
import com.tano.sales.cliente.projection.ClienteProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

/**
 * Spring Data JPA repository for the Cliente entity.
 * Provides methods to perform CRUD operations and to retrieve projections.
 */
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    /**
     * Find a projection of the Cliente entity by its ID.
     *
     * @param id the ID of the Cliente
     * @return an Optional containing the projected Cliente, or empty if not found
     */
    @Query("SELECT c FROM Cliente c WHERE c.clienteId = :id")
    Optional<ClienteProjection> findProjectionById(@Param("id") Long id);

    /**
     * Find all projections of the Cliente entity.
     *
     * @return a list of all projected Clientes
     */
    @Query("SELECT c FROM Cliente c")
    List<ClienteProjection> findAllProjections();
}