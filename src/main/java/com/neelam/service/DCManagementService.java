package com.neelam.service;

import com.neelam.bindings.*;

import java.util.List;

public interface DCManagementService {
    public Integer generateCaseNo(Integer appID);
    public List<String> showAllPlans();
    public Integer savePlanSelection(PlanSelectionInputs plans);
    public Integer saveIncomeDetails(IncomeDetails income);
    public Integer saveEducationDetails(EductionDetails education);
    public Integer saveChildrenDetails(List<ChildrenDetails> children);
    public SummaryReport showSummary(Integer caseNo);


}
