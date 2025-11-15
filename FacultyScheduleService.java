package com.college.faculty_substitution.service;

import com.college.faculty_substitution.dto.ScheduleDTO;
import com.college.faculty_substitution.model.FacultyUser;
import com.college.faculty_substitution.model.TimetableEntry;
import com.college.faculty_substitution.repository.FacultyUserRepository;
import com.college.faculty_substitution.repository.TimetableEntryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FacultyScheduleService {

    @Autowired
    private TimetableEntry scheduleRepo;

    @Autowired
    private FacultyUserRepository facultyRepo;

    public List<ScheduleDTO> getScheduleForFaculty(String facultyId) {
        List<TimetableEntry> schedules = scheduleRepo.findByFacultyUser_FacultyId(facultyId);
        return schedules.stream()
                .map(s -> new ScheduleDTO(s.SubstitutionRequestControllergetDay(), s.getPeriod(), s.getSubject(), s.getClassroom()))
                .collect(Collectors.toList());
    }

    public List<FacultyUser> getAvailableFaculty(String day, int period) {
        List<String> busyFacultyIds = scheduleRepo.findBusyFacultyIds(day, period);
        return facultyRepo.findAll().stream()
                .filter(f -> !busyFacultyIds.contains(f.getFacultyId()))
                .collect(Collectors.toList());
    }
}
