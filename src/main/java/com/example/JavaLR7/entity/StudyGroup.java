package com.example.JavaLR7.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "STUDY_GROUPS")
public class StudyGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "group_name", nullable = false, unique = true)
    private String groupName;

    @Column(name = "course_year")
    private Integer courseYear;

    public StudyGroup() {}

    public StudyGroup(Long id, String groupName, Integer courseYear, String faculty) {
        this.id = id;
        this.groupName = groupName;
        this.courseYear = courseYear;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public Integer getCourseYear() {
        return courseYear;
    }

    public void setCourseYear(Integer courseYear) {
        this.courseYear = courseYear;
    }

    @Override
    public String toString() {
        return "StudyGroup{" +
                "id=" + id +
                ", groupName='" + groupName + '\'' +
                ", courseYear=" + courseYear +
                '}';
    }
}