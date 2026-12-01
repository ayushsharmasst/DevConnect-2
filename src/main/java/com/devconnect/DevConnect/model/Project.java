package com.devconnect.DevConnect.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Project {
    private Long id;
    private String title;
    private String description;
    private List<String> techStack;
    private String repoURL;
    private String liveURL;
    private Long developerId;
    private List<Long> members;
    private LocalDateTime createdAt;

    public Project() {
        this.createdAt = LocalDateTime.now();
        this.techStack = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public Project(String title, String description, Long developerId) {
        this.title = title;
        this.description = description;
        this.developerId = developerId;
        this.createdAt = LocalDateTime.now();
        this.techStack = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTechStack() {
        return techStack;
    }

    public void setTechStack(List<String> techStack) {
        this.techStack = techStack;
    }

    public void addTech(String tech) {
        if (this.techStack == null) {
            this.techStack = new ArrayList<>();
        }
        this.techStack.add(tech);
    }

    public void addTechStack(List<String> techStack) {
        if (this.techStack == null) {
            this.techStack = new ArrayList<>();
        }
        this.techStack.addAll(techStack);
    }

    public String getRepoURL() {
        return repoURL;
    }

    public void setRepoURL(String repoURL) {
        this.repoURL = repoURL;
    }

    public String getLiveURL() {
        return liveURL;
    }

    public void setLiveURL(String liveURL) {
        this.liveURL = liveURL;
    }

    public Long getDeveloperId() {
        return developerId;
    }

    public void setDeveloperId(Long developerId) {
        this.developerId = developerId;
    }

    public List<Long> getMembers() {
        return members;
    }

    public void setMembers(List<Long> members) {
        this.members = members;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
