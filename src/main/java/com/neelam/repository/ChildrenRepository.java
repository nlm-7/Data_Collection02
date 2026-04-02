package com.neelam.repository;

import com.neelam.entity.DcChildren;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChildrenRepository extends JpaRepository<DcChildren,Integer> {
    public List<DcChildren> findByCaseNo(int caseNo);
}
