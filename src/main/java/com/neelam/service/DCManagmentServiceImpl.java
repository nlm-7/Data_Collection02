package com.neelam.service;

import com.neelam.bindings.*;
import com.neelam.entity.*;
import com.neelam.repository.*;
import lombok.Data;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Data
public class DCManagmentServiceImpl implements DCManagementService{

    @Autowired
    private DcCaseRepository caseRepository;

    @Autowired
    private IApplicationRegistrationRepository citizenAppRepo;

    @Autowired
    private PlanRepository planRepository;

    @Autowired
    private DcIncomeRepository incomeRepo;

    @Autowired
    private DcEducationRepository educationRepo;

    @Autowired
    private ChildrenRepository childrenRepo;


    @Override
    public Integer generateCaseNo(Integer appID) {
        //load citizen data
        Optional<CitizenAppRegEntity>  appCitizen= citizenAppRepo.findById(appID);
        if(appCitizen.isPresent()){
            DcCase caseEntity=new DcCase();
            caseEntity.setAppID(appID);
            return caseRepository.save(caseEntity).getCaseNo();
        }
        return 0;
    }

    @Override
    public List<String> showAllPlans() {
        List<PlanEntity> planlist= planRepository.findAll();
        //get plan names using streamAPI
        List<String> plansNamelist=planlist.stream().map(plan->plan.getPlanName()).toList();
        return plansNamelist;
    }

    @Override
    public Integer savePlanSelection(PlanSelectionInputs plans) {
         //Load DcCaseEntity Object
          Optional<DcCase> opt =caseRepository.findById(plans.getCaseNo());
          if(opt.isPresent()){
            DcCase caseEntity=opt.get();
            caseEntity.setPlanID(plans.getPlanID());

        //update the dc entity with plan id
           caseRepository.save(caseEntity);
           return caseEntity.getCaseNo();

        }
        return 0;
    }

    @Override
    public Integer saveIncomeDetails(IncomeDetails income) {
        //convert binding obj data into entity obj data
        DcIncome incomeEntity= new DcIncome();
        BeanUtils.copyProperties(income,incomeEntity);
        //save the income details
        incomeRepo.save(incomeEntity);
        //return case no
        return  income.getCaseNo();
    }


    @Override
    public Integer saveEducationDetails(EductionDetails education) {
        //convert binding obj data into entity obj data
        DcEducation educationEntity= new DcEducation();
        BeanUtils.copyProperties(education,educationEntity);
        //save the education details
        educationRepo.save(educationEntity);
        return  education.getCaseNo();
    }



    @Override
    public Integer saveChildrenDetails(List<ChildrenDetails> children) {
        //convert each binding class obj to each entity class obj
        children.forEach(child->{
            DcChildren childEntity= new DcChildren();
            BeanUtils.copyProperties(child,childEntity);
            //save each enitity obj
            childrenRepo.save(childEntity);

        });

        return children.get(0).getCaseNo();
    }



    @Override
    public SummaryReport showSummary(Integer caseNo) {

        if (caseNo == null) {
            throw new IllegalArgumentException("Case number must not be null");
        }

        // Fetch case
        Optional<DcCase> optCase = caseRepository.findById(caseNo);

        if (optCase.isEmpty()) {
            throw new RuntimeException("No case found with caseNo: " + caseNo);
        }

        DcCase caseEntity = optCase.get();

        String planName = null;
        Integer appId = caseEntity.getAppID();

        // Fetch plan if planId exists
        Integer planId = caseEntity.getPlanID();
        if (planId != null) {
            Optional<PlanEntity> optPlan = planRepository.findById(planId);
            if (optPlan.isPresent()) {
                planName = optPlan.get().getPlanName();
            }
        }

        // Fetch citizen if appId exists
        CitizenAppRegInput citizenInput = new CitizenAppRegInput();
        if (appId != null) {
            Optional<CitizenAppRegEntity> optCitizen = citizenAppRepo.findById(appId);
            if (optCitizen.isPresent()) {
                BeanUtils.copyProperties(optCitizen.get(), citizenInput);
            }
        }

        // Fetch income
        DcIncome incomeEntity = incomeRepo.findByCaseNo(caseNo);
        IncomeDetails incomeDetails = new IncomeDetails();
        if (incomeEntity != null) {
            BeanUtils.copyProperties(incomeEntity, incomeDetails);
        }

        // Fetch education
        DcEducation educationEntity = educationRepo.findByCaseNo(caseNo);
        EductionDetails educationDetails = new EductionDetails();
        if (educationEntity != null) {
            BeanUtils.copyProperties(educationEntity, educationDetails);
        }

        // Fetch children
        List<DcChildren> childrenEntities = childrenRepo.findByCaseNo(caseNo);
        List<ChildrenDetails> childrenList = new ArrayList<>();

        if (childrenEntities != null && !childrenEntities.isEmpty()) {
            for (DcChildren childEntity : childrenEntities) {
                ChildrenDetails child = new ChildrenDetails();
                BeanUtils.copyProperties(childEntity, child);
                childrenList.add(child);
            }
        }

        // Prepare summary
        SummaryReport report = new SummaryReport();
        report.setPlanName(planName);
        report.setIncomeDetails(incomeDetails);
        report.setEductionDetails(educationDetails);
        report.setChildrenDetails(childrenList);
        report.setCitizenAppRegInput(citizenInput);

        return report;
    }
}
