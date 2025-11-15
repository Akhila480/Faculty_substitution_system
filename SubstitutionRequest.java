package com.college.faculty_substitution.model;

import jakarta.persistence.*;

@Entity
@Table(name = "substitution_requests")
public class SubstitutionRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "from_faculty_id", nullable = false)
    private String fromFacultyId;

    @Column(name = "to_faculty_id", nullable = false)
    private String toFacultyId;

    @Column(nullable = false)
    private String day;

    @Column(nullable = false)
    private int period;

    @Column(nullable = false)
    private String status = "PENDING";

    // Constructors
    public SubstitutionRequest() {
    }

    public SubstitutionRequest(String fromFacultyId, String toFacultyId, String day, int period, String status) {
        this.fromFacultyId = fromFacultyId;
        this.toFacultyId = toFacultyId;
        this.day = day;
        this.period = period;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFromFacultyId() {
        return fromFacultyId;
    }

    public void setFromFacultyId(String fromFacultyId) {
        this.fromFacultyId = fromFacultyId;
    }

    public String getToFacultyId() {
        return toFacultyId;
    }

    public void setToFacultyId(String toFacultyId) {
        this.toFacultyId = toFacultyId;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public int getPeriod() {
        return period;
    }

    public void setPeriod(int period) {
        this.period = period;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // toString (optional for logging)
    @Override
    public String toString() {
        return "SubstitutionRequest{" +
                "id=" + id +
                ", fromFacultyId='" + fromFacultyId + '\'' +
                ", toFacultyId='" + toFacultyId + '\'' +
                ", day='" + day + '\'' +
                ", period=" + period +
                ", status='" + status + '\'' +
                '}';
    }
}

