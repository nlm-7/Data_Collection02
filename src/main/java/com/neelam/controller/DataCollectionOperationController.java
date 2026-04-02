package com.neelam.controller;


import com.neelam.bindings.*;
import com.neelam.service.DCManagementService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/dc-api")

public class DataCollectionOperationController {

    @Autowired
    private DCManagementService dcService;

    @GetMapping("/planNames")
    public ResponseEntity<List<String>> displayPlanNames() {
        //use service
        List<String> listPlanNames = dcService.showAllPlans();
        return new ResponseEntity<List<String>>(listPlanNames, HttpStatus.OK);
    }

    @PostMapping("/generateCaseNo/{appId}")
    public ResponseEntity<Integer> generateCaseNo(@PathVariable Integer appId) {
        //use service
        Integer caseNo = dcService.generateCaseNo(appId);
        return new ResponseEntity<Integer>(caseNo, HttpStatus.OK);
    }

    @PutMapping("/updatePlanSelection")
    public ResponseEntity<Integer> savePlanSelection(@RequestBody PlanSelectionInputs inputs) {
        //use service
        Integer caseNo = dcService.savePlanSelection(inputs);
        return new ResponseEntity<Integer>(caseNo, HttpStatus.CREATED);
    }

    @PostMapping("/saveIncome")
    public ResponseEntity<Integer> saveIncomeDetails(@RequestBody IncomeDetails income) {
        //use service
        Integer caseNo = dcService.saveIncomeDetails(income);
        return new ResponseEntity<Integer>(caseNo,HttpStatus.CREATED);
    }

    @PostMapping("/saveEducation")
    public ResponseEntity<Integer> saveEducationDetails(@RequestBody EductionDetails education) {
        //use service
        Integer caseNo = dcService.saveEducationDetails(education);
        return new ResponseEntity<Integer>(caseNo,HttpStatus.CREATED);
    }

    @PostMapping("/saveChildren")
    public ResponseEntity<Integer> saveChildrenDetails(@RequestBody List<ChildrenDetails> children) {
        //use service
        Integer caseNo = dcService.saveChildrenDetails(children);
        return new ResponseEntity<Integer>(caseNo,HttpStatus.CREATED);
    }

    @GetMapping("/summary/{caseNo}")
    public ResponseEntity<SummaryReport> showSummaryReport(@PathVariable Integer caseNo) {
        //use service
        SummaryReport report  = dcService.showSummary(caseNo);
        return new ResponseEntity<SummaryReport>(report,HttpStatus.OK);
    }

}
