package com.shipka.cowork_flow.space.dto;

import java.util.Collections;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.shipka.cowork_flow.space.domain.Space;

@Component 
public class SpaceMapper {

    public Space toEntity(CreateSpaceRequest request){
        if(request == null){
            return null;
        }
        return new Space(
            request.name().trim(),
            request.description(),
            request.type(),
            request.capacity(),
            request.hourlyRate(),
            request.amenities()
        );

    }

    public SpaceResponse toResponse(Space space) {

        if(space == null){
            return null;
        }

        Set<String> amenities = space.getAmenities() != null 
        ? Set.copyOf(space.getAmenities()) 
        : Collections.emptySet();

        return new SpaceResponse(
            space.getId(),
            space.getName(),
            space.getDescription(),
            space.getType(),
            space.getCapacity(),
            space.getHourlyRate(),
            space.isActive(),
            amenities,
            space.getCreatedAt()
        );
    }

}
