package com.enigma.testpertamina.springboot.controller.master;

import com.enigma.testpertamina.springboot.model.dto.PositionDTO;
import com.enigma.testpertamina.springboot.model.request.PositionRequest;
import com.enigma.testpertamina.springboot.model.response.BaseResponse;
import com.enigma.testpertamina.springboot.service.master.PositionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/positions")
@RequiredArgsConstructor
@Tag(name = "Position Management", description = "API untuk mengelola data jabatan. 🔒 MEMERLUKAN LOGIN TERLEBIH DAHULU")
public class PositionController {

    private final PositionService positionService;

    @GetMapping
    @Operation(summary = "Get all positions", description = "🔒 Mengambil semua data jabatan yang aktif. Memerlukan session login yang valid (login dulu di /auth/login)")
    public BaseResponse<List<PositionDTO>> getAll() {
        List<PositionDTO> positions = positionService.getAllActive();
        return BaseResponse.ok("Berhasil mengambil data positions", positions);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get position by ID", description = "🔒 Mengambil data jabatan berdasarkan ID. Memerlukan session login yang valid")
    public BaseResponse<PositionDTO> getById(
            @Parameter(description = "ID Position", example = "1", required = true)
            @PathVariable Integer id) {
        PositionDTO position = positionService.getById(id);
        return BaseResponse.ok("Berhasil mengambil data position", position);
    }

    @PostMapping
    @Operation(summary = "Create new position", description = "🔒 Menambahkan jabatan baru. Memerlukan session login yang valid")
    public BaseResponse<PositionDTO> create(
            @Parameter(description = "Data Position", required = true)
            @Valid @RequestBody PositionRequest request) {
        PositionDTO position = positionService.create(request);
        return BaseResponse.ok("Berhasil menambahkan position", position);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update position", description = "🔒 Mengupdate data jabatan. Memerlukan session login yang valid")
    public BaseResponse<PositionDTO> update(
            @Parameter(description = "ID Position", example = "1", required = true)
            @PathVariable Integer id,
            @Parameter(description = "Data Position", required = true)
            @Valid @RequestBody PositionRequest request) {
        PositionDTO position = positionService.update(id, request);
        return BaseResponse.ok("Berhasil mengupdate data position", position);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete position", description = "🔒 Soft delete jabatan (is_delete = 1). Memerlukan session login yang valid")
    public BaseResponse<Void> delete(
            @Parameter(description = "ID Position", example = "1", required = true)
            @PathVariable Integer id) {
        positionService.delete(id);
        return BaseResponse.ok("Berhasil menghapus data position", null);
    }

}
