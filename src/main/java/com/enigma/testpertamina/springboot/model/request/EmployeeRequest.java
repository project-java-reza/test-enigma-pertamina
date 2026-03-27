package com.enigma.testpertamina.springboot.model.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload untuk create/update employee")
public class EmployeeRequest {

    @Schema(description = "Nama lengkap karyawan", example = "John Doe", required = true)
    @NotNull(message = "Name tidak boleh kosong")
    @Size(max = 255, message = "Name maksimal 255 karakter")
    private String name;

    @Schema(description = "Tanggal lahir", example = "1990-01-15")
    private LocalDate birthDate;

    @Schema(description = "ID Position", example = "1", required = true)
    @NotNull(message = "Position tidak boleh kosong")
    private Integer positionId;

    @Schema(description = "Nomor Identitas (NIP)", example = "1234567890")
    @Size(max = 50, message = "ID Number maksimal 50 karakter")
    private String idNumber;

    @Schema(description = "Gender (1 = Pria, 2 = Wanita)", example = "1", required = true)
    @NotNull(message = "Gender tidak boleh kosong")
    private Integer gender;

}
