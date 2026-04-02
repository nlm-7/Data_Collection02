package com.neelam.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="DC_Education")
@Data
public class DcEducation {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @SequenceGenerator(name="gen1_seq", initialValue = 1, allocationSize = 1)
    private Integer educationID;

    private Integer caseNo;


    @Column(length = 40)
    private String qualification;
    @Column(length = 4)
    private Integer gradYear;

}
