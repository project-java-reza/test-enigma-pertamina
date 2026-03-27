package com.enigma.testpertamina.springboot.service.master.impl;

import com.enigma.testpertamina.springboot.dao.EmployeeDAO;
import com.enigma.testpertamina.springboot.dao.PositionDAO;
import com.enigma.testpertamina.springboot.entity.master.Employee;
import com.enigma.testpertamina.springboot.entity.master.Position;
import com.enigma.testpertamina.springboot.mapper.master.EmployeeMapper;
import com.enigma.testpertamina.springboot.model.dto.EmployeeDTO;
import com.enigma.testpertamina.springboot.model.request.EmployeeRequest;
import com.enigma.testpertamina.springboot.service.master.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeDAO employeeDAO;
    private final PositionDAO positionDAO;
    private final EmployeeMapper employeeMapper;

    @Override
    public Page<EmployeeDTO> getAllActive(Pageable pageable) {
        // HQL: FROM Employee e WHERE e.isDelete = 0 ORDER BY e.{sortBy} {sortDir}
        Page<Employee> employees = employeeDAO.getListForPagination(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                "id",
                "desc"
        );
        return employees.map(employeeMapper::toDTO);
    }

    @Override
    public EmployeeDTO getById(Integer id) {
        // HQL: SELECT e FROM Employee e JOIN FETCH e.position WHERE e.id = :id AND e.isDelete = 0
        Employee employee = employeeDAO.getById(id);
        if (employee == null) {
            throw new RuntimeException("Employee dengan id " + id + " tidak ditemukan");
        }
        return employeeMapper.toDTO(employee);
    }

    @Override
    @Transactional
    public EmployeeDTO create(EmployeeRequest request) {
        // HQL: FROM Position p WHERE p.id = :id AND p.isDelete = 0
        Position position = positionDAO.getById(request.getPositionId());
        if (position == null) {
            throw new RuntimeException("Position dengan id " + request.getPositionId() + " tidak ditemukan");
        }

        // HQL: SELECT COUNT(e) FROM Employee e WHERE e.idNumber = :idNumber AND e.isDelete = 0
        if (request.getIdNumber() != null && !request.getIdNumber().isEmpty()) {
            if (employeeDAO.existsByIdNumber(request.getIdNumber())) {
                throw new RuntimeException("ID Number " + request.getIdNumber() + " sudah digunakan");
            }
        }

        // Validate gender
        if (request.getGender() != 1 && request.getGender() != 2) {
            throw new RuntimeException("Gender harus 1 (Pria) atau 2 (Wanita)");
        }

        Employee employee = employeeMapper.toEntity(request, position);
        Employee savedEmployee = employeeDAO.insert(employee);
        return employeeMapper.toDTO(savedEmployee);
    }

    @Override
    @Transactional
    public EmployeeDTO update(Integer id, EmployeeRequest request) {
        // HQL: SELECT e FROM Employee e JOIN FETCH e.position WHERE e.id = :id AND e.isDelete = 0
        Employee existingEmployee = employeeDAO.getById(id);
        if (existingEmployee == null) {
            throw new RuntimeException("Employee dengan id " + id + " tidak ditemukan");
        }

        // HQL: FROM Position p WHERE p.id = :id AND p.isDelete = 0
        Position position = positionDAO.getById(request.getPositionId());
        if (position == null) {
            throw new RuntimeException("Position dengan id " + request.getPositionId() + " tidak ditemukan");
        }

        // HQL: SELECT COUNT(e) FROM Employee e WHERE e.idNumber = :idNumber AND e.id != :id AND e.isDelete = 0
        if (request.getIdNumber() != null && !request.getIdNumber().isEmpty()) {
            if (employeeDAO.existsByIdNumberAndIdNot(request.getIdNumber(), id)) {
                throw new RuntimeException("ID Number " + request.getIdNumber() + " sudah digunakan");
            }
        }

        // Validate gender
        if (request.getGender() != 1 && request.getGender() != 2) {
            throw new RuntimeException("Gender harus 1 (Pria) atau 2 (Wanita)");
        }

        Employee updatedEmployee = employeeMapper.updateEntity(existingEmployee, request, position);
        Employee savedEmployee = employeeDAO.update(updatedEmployee);
        return employeeMapper.toDTO(savedEmployee);
    }

    @Override
    public void delete(Integer id) {
        // HQL: UPDATE Employee e SET e.isDelete = 1 WHERE e.id = :id
        employeeDAO.delete(id);
    }

}
