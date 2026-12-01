package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.model.Project;

import java.util.List;

public interface ProjectService {
    Project createProject(Project project);

    List<Project> getAllProjects();

    List<Project> getProjectsBySkill(String skill);

    List<Project> getAllProjectsForDeveloper(Long developerId);

    Project updateProject(Long id, Project project);
}
