package com.neelam.repository;

import com.neelam.entity.CitizenAppRegEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IApplicationRegistrationRepository extends JpaRepository<CitizenAppRegEntity,Integer> {

}
