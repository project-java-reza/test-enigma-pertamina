package com.enigma.testpertamina.springboot.service.master;

import com.enigma.testpertamina.springboot.model.dto.EmployeeDTO;
import com.enigma.testpertamina.springboot.model.request.EmployeeRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface EmployeeService {

    Page<EmployeeDTO> getAllActive(Pageable pageable);

    EmployeeDTO getById(Integer id);

    EmployeeDTO create(EmployeeRequest request);

    EmployeeDTO update(Integer id, EmployeeRequest request);

    void delete(Integer id);

}
