package com.enigma.testpertamina.springboot.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Data Transfer Object untuk Position")
public class PositionDTO {

    @Schema(description = "ID Position", example = "1")
    private Integer id;

    @Schema(description = "Kode jabatan", example = "MGR")
    private String code;

    @Schema(description = "Nama jabatan", example = "Manager")
    private String name;
}
