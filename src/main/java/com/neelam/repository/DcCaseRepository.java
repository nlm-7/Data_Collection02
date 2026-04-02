package com.neelam.repository;

import com.neelam.entity.DcCase;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DcCaseRepository extends JpaRepository<DcCase,Integer> {

}
