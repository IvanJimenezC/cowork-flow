package com.shipka.cowork_flow.space.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import com.shipka.cowork_flow.space.domain.Space;


public interface SpaceRepository extends JpaRepository<Space, UUID>, JpaSpecificationExecutor<Space> {
    // Aquí puedes agregar métodos de consulta personalizados si es necesario

    boolean existsByNameIgnoreCase(String name);
}
