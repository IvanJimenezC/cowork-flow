package com.shipka.cowork_flow.space.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Set;
import java.util.UUID;

import com.shipka.cowork_flow.space.domain.SpaceType;

public record SpaceResponse (

    UUID id,
    String name,
    String description,
    SpaceType type,
    int capacity,
    BigDecimal hourlyRate,
    boolean active,
    Set<String> amenities,
    Instant createdAt
    
) {}
