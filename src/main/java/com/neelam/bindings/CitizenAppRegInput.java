package com.neelam.bindings;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CitizenAppRegInput {

  private String fullName;
  private String gender;
  private String email;
  private Long phoneNo;
  private Long ssn;;
  private LocalDate dob;
}
