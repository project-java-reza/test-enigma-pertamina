package com.enigma.testpertamina.springboot.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload untuk create/update position")
public class PositionRequest {

    @Schema(description = "Kode jabatan (maksimal 10 karakter)", example = "MGR", required = true)
    @NotBlank(message = "Code tidak boleh kosong")
    @Size(max = 10, message = "Code maksimal 10 karakter")
    private String code;

    @Schema(description = "Nama jabatan", example = "Manager", required = true)
    @NotBlank(message = "Name tidak boleh kosong")
    @Size(max = 100, message = "Name maksimal 100 karakter")
    private String name;

}
