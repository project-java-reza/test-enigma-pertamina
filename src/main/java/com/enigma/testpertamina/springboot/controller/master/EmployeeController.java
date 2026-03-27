package com.enigma.testpertamina.springboot.controller.master;

import com.enigma.testpertamina.springboot.model.dto.EmployeeDTO;
import com.enigma.testpertamina.springboot.model.dto.PositionDTO;
import com.enigma.testpertamina.springboot.model.request.EmployeeRequest;
import com.enigma.testpertamina.springboot.model.response.BaseResponse;
import com.enigma.testpertamina.springboot.service.master.EmployeeService;
import com.enigma.testpertamina.springboot.service.master.PositionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Employee Management", description = "API untuk mengelola data karyawan. 🔒 MEMERLUKAN LOGIN TERLEBIH DAHULU")
public class EmployeeController {

    private final EmployeeService employeeService;
    private final PositionService positionService;

    @GetMapping({"/api/v1/employees", "/api/employees"})
    @Operation(summary = "Get all employees", description = "🔒 Mengambil semua data karyawan dengan pagination. Memerlukan session login yang valid (login dulu di /auth/login)")
    public BaseResponse<Map<String, Object>> getAll(
            @Parameter(description = "Nomor halaman (mulai dari 1)", example = "1")
            @RequestParam(defaultValue = "1") int pageNumber,
            @Parameter(description = "Ukuran halaman", example = "10")
            @RequestParam(defaultValue = "10") int pageSize,
            @Parameter(description = "Field untuk sorting", example = "id")
            @RequestParam(defaultValue = "id") String sortColumn,
            @Parameter(description = "Arah sorting (asc/desc)", example = "desc")
            @RequestParam(defaultValue = "desc") String sortColumnDir) {

        Sort sort = sortColumnDir.equalsIgnoreCase("asc") ? Sort.by(sortColumn).ascending() : Sort.by(sortColumn).descending();
        // Convert 1-based page number to 0-based for Spring Data
        Pageable pageable = PageRequest.of(pageNumber - 1, pageSize, sort);

        Page<EmployeeDTO> employees = employeeService.getAllActive(pageable);
        List<PositionDTO> positions = positionService.getAllActive();

        Map<String, Object> response = new HashMap<>();
        response.put("employees", employees.getContent());
        response.put("positions", positions);
        response.put("currentPage", employees.getNumber() + 1); // Convert 0-based to 1-based
        response.put("totalPages", employees.getTotalPages());
        response.put("totalElements", employees.getTotalElements());
        response.put("pageSize", employees.getSize());

        return BaseResponse.ok("Berhasil mengambil data employees", response);
    }

    @GetMapping({"/api/v1/employees/{id}", "/api/employees/{id}"})
    @Operation(summary = "Get employee by ID", description = "🔒 Mengambil data karyawan berdasarkan ID. Memerlukan session login yang valid")
    public BaseResponse<Map<String, Object>> getById(
            @Parameter(description = "ID Employee", example = "1", required = true)
            @PathVariable Integer id) {

        EmployeeDTO employee = employeeService.getById(id);
        List<PositionDTO> positions = positionService.getAllActive();

        Map<String, Object> response = new HashMap<>();
        response.put("employee", employee);
        response.put("positions", positions);

        return BaseResponse.ok("Berhasil mengambil data employee", response);
    }

    @PostMapping({"/api/v1/employees", "/api/employees"})
    @Operation(summary = "Create new employee", description = "🔒 Menambahkan karyawan baru. Memerlukan session login yang valid")
    public BaseResponse<EmployeeDTO> create(
            @Parameter(description = "Data Employee", required = true)
            @Valid @RequestBody EmployeeRequest request) {
        EmployeeDTO employee = employeeService.create(request);
        return BaseResponse.ok("Berhasil menambahkan employee", employee);
    }

    @PutMapping({"/api/v1/employees/{id}", "/api/employees/{id}"})
    @Operation(summary = "Update employee", description = "🔒 Mengupdate data karyawan. Memerlukan session login yang valid")
    public BaseResponse<EmployeeDTO> update(
            @Parameter(description = "ID Employee", example = "1", required = true)
            @PathVariable Integer id,
            @Parameter(description = "Data Employee", required = true)
            @Valid @RequestBody EmployeeRequest request) {
        EmployeeDTO employee = employeeService.update(id, request);
        return BaseResponse.ok("Berhasil mengupdate data employee", employee);
    }

    @DeleteMapping({"/api/v1/employees/{id}", "/api/employees/{id}"})
    @Operation(summary = "Delete employee", description = "🔒 Soft delete karyawan (is_delete = 1). Memerlukan session login yang valid")
    public BaseResponse<Void> delete(
            @Parameter(description = "ID Employee", example = "1", required = true)
            @PathVariable Integer id) {
        employeeService.delete(id);
        return BaseResponse.ok("Berhasil menghapus data employee", null);
    }

}
