package com.enigma.testpertamina.springboot.mapper.master;

import com.enigma.testpertamina.springboot.entity.master.Employee;
import com.enigma.testpertamina.springboot.entity.master.Position;
import com.enigma.testpertamina.springboot.model.dto.EmployeeDTO;
import com.enigma.testpertamina.springboot.model.dto.PositionDTO;
import com.enigma.testpertamina.springboot.model.request.EmployeeRequest;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public EmployeeDTO toDTO(Employee employee) {
        if (employee == null) {
            return null;
        }

        PositionDTO positionDTO = null;
        if (employee.getPosition() != null) {
            positionDTO = new PositionDTO(
                    employee.getPosition().getId(),
                    employee.getPosition().getCode(),
                    employee.getPosition().getName()
            );
        }

        return new EmployeeDTO(
                employee.getId(),
                employee.getName(),
                employee.getBirthDate(),
                positionDTO,
                employee.getIdNumber(),
                employee.getGender(),
                getGenderLabel(employee.getGender())
        );
    }

    public Employee toEntity(EmployeeRequest request, Position position) {
        if (request == null) {
            return null;
        }

        return Employee.builder()
                .name(request.getName())
                .birthDate(request.getBirthDate())
                .position(position)
                .idNumber(request.getIdNumber())
                .gender(request.getGender())
                .isDelete(0)
                .build();
    }

    public Employee updateEntity(Employee existingEmployee, EmployeeRequest request, Position position) {
        if (existingEmployee == null || request == null) {
            return null;
        }

        existingEmployee.setName(request.getName());
        existingEmployee.setBirthDate(request.getBirthDate());
        existingEmployee.setPosition(position);
        existingEmployee.setIdNumber(request.getIdNumber());
        existingEmployee.setGender(request.getGender());

        return existingEmployee;
    }

    private String getGenderLabel(Integer gender) {
        if (gender == null) {
            return null;
        }
        return gender == 1 ? "Pria" : "Wanita";
    }

}
