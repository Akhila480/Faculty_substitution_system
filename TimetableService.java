package com.college.faculty_substitution.service;

import com.college.faculty_substitution.model.Timetable;
import com.college.faculty_substitution.repository.TimetableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TimetableService {

    @Autowired
    private TimetableRepository timetableRepository;

    public List<Timetable> getAllTimetables() {
        return timetableRepository.findAll();
    }

    public Optional<Timetable> getTimetableById(Long id) {
        return timetableRepository.findById(id);
    }

    public List<Timetable> getByFacultyId(String facultyId) {
        return timetableRepository.findByFacultyId(facultyId);
    }

    public List<Timetable> getByClassName(String className) {
        return timetableRepository.findByClassName(className);
    }

    public List<Timetable> getByDayAndPeriod(String day, int period) {
        return timetableRepository.findByDayAndPeriod(day, period);
    }

    public Timetable saveOrUpdateTimetable(Timetable timetable) {
        return timetableRepository.save(timetable);
    }

    public void deleteTimetable(Long id) {
        timetableRepository.deleteById(id);
    }
}