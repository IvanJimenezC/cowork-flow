package com.shipka.cowork_flow.space.repository;

import java.math.BigDecimal;

import org.springframework.data.jpa.domain.Specification;

import com.shipka.cowork_flow.space.domain.Space;
import com.shipka.cowork_flow.space.domain.SpaceType;

public final class SpaceSpecifications {

    private SpaceSpecifications() {
        // Constructor privado para evitar instanciación
        throw new UnsupportedOperationException("Clase de utilidad, no instanciable");
    }

    public static Specification<Space> isActive() {
        return (root, query, cb) -> cb.isTrue(root.get("active"));
        
    }

    public static Specification<Space> hasType(SpaceType type) {
        return (root, query, cb) -> type == null ? null : cb.equal(root.get("type"), type);
    }

    public static Specification<Space> minimumCapacity(Integer minCapacity) {
        return (root, query, cb) -> minCapacity == null ? null : cb.greaterThanOrEqualTo(root.get("capacity"), minCapacity);
    }

    public static Specification<Space> maximumHourlyRate(BigDecimal maxRate) {
        return (root, query, cb) -> maxRate == null ? null : cb.lessThanOrEqualTo(root.get("hourlyRate"), maxRate);
    }

    

}

