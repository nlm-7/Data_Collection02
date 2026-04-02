package com.neelam.bindings;

import lombok.Data;

import java.time.LocalDate;
@Data


public class ChildrenDetails {
    private Integer childId;
    private Integer caseNo;
    private LocalDate childDOB;
    private Long childSSN;
}
