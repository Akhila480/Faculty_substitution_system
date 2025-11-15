package com.college.faculty_substitution.repository;

import com.college.faculty_substitution.model.SubstitutionRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubstitutionRequestRepository extends JpaRepository<SubstitutionRequest, Long> {

    // Get all requests sent to a particular faculty
    List<SubstitutionRequest> findByToFacultyId(String toFacultyId);

    // Get all requests sent by a particular faculty
    List<SubstitutionRequest> findByFromFacultyId(String fromFacultyId);

    // Get requests for a specific day and period
    List<SubstitutionRequest> findByDayAndPeriod(String day, int period);
}
