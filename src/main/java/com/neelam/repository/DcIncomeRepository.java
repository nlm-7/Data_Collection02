package com.neelam.repository;

import com.neelam.entity.DcIncome;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DcIncomeRepository extends JpaRepository<DcIncome,Integer> {
        public DcIncome findByCaseNo(int caseNo);
}
