package com.enigma.testpertamina.springboot.entity.master;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.time.LocalDate;

@Entity
@Table(name = "T2_EMPLOYEE")
@Data
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@SQLDelete(sql = "UPDATE T2_EMPLOYEE SET is_delete = 1 WHERE id = ?")
@Where(clause = "is_delete = 0")
@Schema(description = "Entity Employee untuk tabel T2_EMPLOYEE")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID Employee (Primary Key)", example = "1")
    private Integer id;

    @Column(name = "name", nullable = false)
    @Schema(description = "Nama lengkap karyawan", example = "John Doe")
    private String name;

    @Column(name = "birth_date")
    @Schema(description = "Tanggal lahir", example = "1990-01-15")
    private LocalDate birthDate;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "position_id", nullable = false)
    @Schema(description = "Jabatan karyawan (relasi ke T1_POSITION)")
    private Position position;

    @Column(name = "id_number", unique = true)
    @Schema(description = "Nomor Identitas (NIP) - Unique", example = "1234567890")
    private String idNumber;

    @Column(name = "gender")
    @Schema(description = "Gender (1 = Pria, 2 = Wanita)", example = "1")
    private Integer gender;

    @Column(name = "is_delete")
    @Schema(description = "Soft delete flag (0 = aktif, 1 = dihapus)", example = "0")
    private Integer isDelete = 0;

}
