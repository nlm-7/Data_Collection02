package com.neelam.bindings;

import lombok.Data;
import org.aspectj.asm.internal.CharOperation;

import java.util.List;

@Data
public class SummaryReport {
    private String planName;
    private IncomeDetails incomeDetails;
    private EductionDetails eductionDetails;
    private List<ChildrenDetails> childrenDetails;
    private CitizenAppRegInput citizenAppRegInput;
}


