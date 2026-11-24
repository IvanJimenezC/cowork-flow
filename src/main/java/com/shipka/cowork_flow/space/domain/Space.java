package com.shipka.cowork_flow.space.domain;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import com.shipka.cowork_flow.shared.audit.AuditableEntity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // Requerido por JPA, evita instanciación vacía fuera del dominio
@Entity
@Table(name = "spaces") 
public class Space extends AuditableEntity {

    @Id 
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private SpaceType type;
    
    @Column(nullable = false)
    private int capacity;

    @Column(name = "hourly_rate", precision = 10, scale = 2, nullable = false)
    private BigDecimal hourlyRate;

    @Column(nullable = false)
    private boolean active = true;

    @Version 
    @Column(nullable = false)
    private Long version;

    @ElementCollection
    @CollectionTable(name = "space_amenities", joinColumns = @JoinColumn(name = "space_id"))
    @Column(name = "amenity", nullable = false, length = 50)
    private Set<String> amenities = new HashSet<>();

    public Space(String name, String description, SpaceType type, int capacity, BigDecimal hourlyRate, Set<String> amenities) {
        this.name = name;
        this.description = description;
        this.type = type;
        this.capacity = capacity;
        this.hourlyRate = hourlyRate;
        if (amenities != null) {
            this.amenities = new HashSet<>(amenities);
        }
        this.active = true;
    }

    public void changeStatus(boolean active) {
        this.active = active;
    }





}


