package com.enigma.testpertamina.springboot.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Data Transfer Object untuk Employee")
public class EmployeeDTO {

    @Schema(description = "ID Employee", example = "1")
    private Integer id;

    @Schema(description = "Nama lengkap karyawan", example = "John Doe")
    private String name;

    @Schema(description = "Tanggal lahir", example = "1990-01-15")
    private LocalDate birthDate;

    @Schema(description = "Data jabatan karyawan")
    private PositionDTO position;

    @Schema(description = "Nomor Identitas (NIP)", example = "1234567890")
    private String idNumber;

    @Schema(description = "Gender (1 = Pria, 2 = Wanita)", example = "1")
    private Integer gender;

    @Schema(description = "Label gender (Pria/Wanita)", example = "Pria")
    private String genderLabel;
}
