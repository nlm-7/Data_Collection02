package com.neelam.entity;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name="DC_Income")
@Data
public class DcIncome {

      @Id
      @GeneratedValue(strategy = GenerationType.AUTO)
      @SequenceGenerator(name="gen1_seq", initialValue = 1, allocationSize = 1)
      private Integer incomeID;

      private Integer caseNo;
      private Integer caseID;
      private Double empIncome;
      private Double propertyIncome;



}





