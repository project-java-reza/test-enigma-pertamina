package com.enigma.testpertamina.springboot.service.master.impl;

import com.enigma.testpertamina.springboot.dao.PositionDAO;
import com.enigma.testpertamina.springboot.entity.master.Position;
import com.enigma.testpertamina.springboot.mapper.master.PositionMapper;
import com.enigma.testpertamina.springboot.model.dto.PositionDTO;
import com.enigma.testpertamina.springboot.model.request.PositionRequest;
import com.enigma.testpertamina.springboot.service.master.PositionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PositionServiceImpl implements PositionService {

    private final PositionDAO positionDAO;
    private final PositionMapper positionMapper;

    @Override
    public List<PositionDTO> getAllActive() {
        // HQL: FROM Position p WHERE p.isDelete = 0
        List<Position> positions = positionDAO.getList();
        return positions.stream()
                .map(positionMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PositionDTO getById(Integer id) {
        // HQL: FROM Position p WHERE p.id = :id AND p.isDelete = 0
        Position position = positionDAO.getById(id);
        if (position == null) {
            throw new RuntimeException("Position dengan id " + id + " tidak ditemukan");
        }
        return positionMapper.toDTO(position);
    }

    @Override
    public PositionDTO create(PositionRequest request) {
        // HQL: SELECT COUNT(p) FROM Position p WHERE p.code = :code AND p.isDelete = 0
        if (positionDAO.existsByCode(request.getCode())) {
            throw new RuntimeException("Code " + request.getCode() + " sudah digunakan");
        }

        Position position = positionMapper.toEntity(request);
        Position savedPosition = positionDAO.insert(position);
        return positionMapper.toDTO(savedPosition);
    }

    @Override
    public PositionDTO update(Integer id, PositionRequest request) {
        // HQL: FROM Position p WHERE p.id = :id AND p.isDelete = 0
        Position existingPosition = positionDAO.getById(id);
        if (existingPosition == null) {
            throw new RuntimeException("Position dengan id " + id + " tidak ditemukan");
        }

        // HQL: SELECT COUNT(p) FROM Position p WHERE p.code = :code AND p.id != :id AND p.isDelete = 0
        if (positionDAO.existsByCodeAndIdNot(request.getCode(), id)) {
            throw new RuntimeException("Code " + request.getCode() + " sudah digunakan");
        }

        Position updatedPosition = positionMapper.updateEntity(existingPosition, request);
        Position savedPosition = positionDAO.update(updatedPosition);
        return positionMapper.toDTO(savedPosition);
    }

    @Override
    public void delete(Integer id) {
        // HQL: UPDATE Position p SET p.isDelete = 1 WHERE p.id = :id
        positionDAO.delete(id);
    }

}
