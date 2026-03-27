package com.enigma.testpertamina.springboot.model.response;

import com.enigma.testpertamina.springboot.model.dto.EmployeeDTO;
import com.enigma.testpertamina.springboot.model.dto.PositionDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeListResponse {
    private List<EmployeeDTO> employees;
    private List<PositionDTO> positions;
    private Integer totalPages;
    private Long totalElements;
    private Integer currentPage;
    private Integer pageSize;
}
