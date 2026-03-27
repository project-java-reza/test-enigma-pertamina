package com.enigma.testpertamina.springboot.mapper.master;

import com.enigma.testpertamina.springboot.entity.master.Position;
import com.enigma.testpertamina.springboot.model.dto.PositionDTO;
import com.enigma.testpertamina.springboot.model.request.PositionRequest;
import org.springframework.stereotype.Component;

@Component
public class PositionMapper {

    public PositionDTO toDTO(Position position) {
        if (position == null) {
            return null;
        }

        return new PositionDTO(
                position.getId(),
                position.getCode(),
                position.getName()
        );
    }

    public Position toEntity(PositionRequest request) {
        if (request == null) {
            return null;
        }

        return Position.builder()
                .code(request.getCode())
                .name(request.getName())
                .isDelete(0)
                .build();
    }

    public Position updateEntity(Position existingPosition, PositionRequest request) {
        if (existingPosition == null || request == null) {
            return null;
        }

        existingPosition.setCode(request.getCode());
        existingPosition.setName(request.getName());

        return existingPosition;
    }

}
