package com.enigma.testpertamina.springboot.entity.master;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "T1_POSITION")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Entity Position untuk tabel T1_POSITION")
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID Position (Primary Key)", example = "1")
    private Integer id;

    @Column(name = "code", nullable = false, length = 10)
    @Schema(description = "Kode jabatan", example = "MGR")
    private String code;

    @Column(name = "name", nullable = false, length = 100)
    @Schema(description = "Nama jabatan", example = "Manager")
    private String name;

    @Column(name = "is_delete")
    @Schema(description = "Soft delete flag (0 = aktif, 1 = dihapus)", example = "0")
    private Integer isDelete = 0;

}
