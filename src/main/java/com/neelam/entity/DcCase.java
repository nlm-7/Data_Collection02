package com.neelam.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="DC_Cases")
@Data
public class DcCase {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @SequenceGenerator(name="gen1_seq",sequenceName = "case_seq", initialValue = 1, allocationSize = 1)
    private Integer caseNo;
    private Integer appID;
    private Integer planID;

}
