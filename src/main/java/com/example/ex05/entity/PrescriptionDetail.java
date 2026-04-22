package com.example.ex05.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;

@Entity
@Table(name = "prescription_details")
@Data
public class PrescriptionDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer quantity; // Số lượng thuốc

    private String dosage; // Liều dùng / Cách dùng (Sáng 1 viên, tối 1 viên...)

    // Liên kết n-1 về Đơn thuốc
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "prescription_id")
    @ToString.Exclude // Bắt buộc: Chặn lỗi StackOverflow khi Lombok tự động in log (vòng lặp vô hạn cha-con)
    private Prescription prescription;

    // Liên kết n-1 về Thuốc (Dựa theo "bảng 3 bảng đã làm ở các bài tập" của bạn)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "medicine_id")
    private Medicine medicine;
}