package com.example.JavaLR7.controller;

import com.example.JavaLR7.dao.StudyGroupRepository;
import com.example.JavaLR7.entity.StudyGroup;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import java.util.Optional;

@Slf4j
@RestController
public class StudyGroupController {

    private final StudyGroupRepository studyGroupRepository;

    @Autowired
    public StudyGroupController(StudyGroupRepository studyGroupRepository) {
        this.studyGroupRepository = studyGroupRepository;
    }

    // Список всех групп
    @GetMapping("/study-groups")
    public ModelAndView listStudyGroups() {
        ModelAndView nav = new ModelAndView("list-study-groups");
        nav.addObject("studyGroups", studyGroupRepository.findAll());
        return nav;
    }

    // Форма добавления новой группы
    @GetMapping("/addStudyGroupForm")
    public ModelAndView addStudyGroupForm() {
        ModelAndView nav = new ModelAndView("add-study-group-form");
        StudyGroup studyGroup = new StudyGroup();
        nav.addObject("studyGroup", studyGroup);
        return nav;
    }

    // Сохранение группы (POST)
    @PostMapping("/saveStudyGroup")
    public RedirectView saveStudyGroup(@ModelAttribute StudyGroup studyGroup) {
        studyGroupRepository.save(studyGroup);
        return new RedirectView("/study-groups");
    }

    // Форма редактирования
    @GetMapping("/showStudyGroupUpdateForm")
    public ModelAndView showStudyGroupUpdateForm(@RequestParam Long groupId) {
        ModelAndView nav = new ModelAndView("add-study-group-form");
        Optional<StudyGroup> optionalGroup = studyGroupRepository.findById(groupId);
        StudyGroup studyGroup = optionalGroup.orElse(new StudyGroup());
        nav.addObject("studyGroup", studyGroup);
        return nav;
    }

    // Удаление группы
    @GetMapping("/deleteStudyGroup")
    public RedirectView deleteStudyGroup(@RequestParam Long groupId) {
        studyGroupRepository.deleteById(groupId);
        return new RedirectView("/study-groups");
    }
}
