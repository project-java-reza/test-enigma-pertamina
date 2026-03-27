package com.enigma.testpertamina.springboot.service.master;

import com.enigma.testpertamina.springboot.model.dto.PositionDTO;
import com.enigma.testpertamina.springboot.model.request.PositionRequest;

import java.util.List;

public interface PositionService {

    List<PositionDTO> getAllActive();

    PositionDTO getById(Integer id);

    PositionDTO create(PositionRequest request);

    PositionDTO update(Integer id, PositionRequest request);

    void delete(Integer id);

}
