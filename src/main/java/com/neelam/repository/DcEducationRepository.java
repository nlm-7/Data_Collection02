package com.neelam.repository;

import com.neelam.entity.DcEducation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DcEducationRepository extends JpaRepository<DcEducation,Integer> {
    public DcEducation findByCaseNo(int caseNo);
}
