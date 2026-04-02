package com.neelam.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.AnyDiscriminatorImplicitValues;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Entity
@Table(name="Plans")
@Data
public class PlanEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer planID;

    @Column(length = 40)
    private String planName;

    private LocalDate startDate;
    private LocalDate endDate;

    @Column(length = 40)
    private String description;


    private String activeSW;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDate createDate;

    @UpdateTimestamp
    @Column(insertable = false)
    private LocalDate updateDate;

    @Column(length = 20)
    private String createdBy;

    @Column(length = 20)
    private String updatedBy;






}
