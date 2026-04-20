package com.example.jobportal.entity;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ProfileUpdateForm {

    @NotNull
    @Size(min = 2, max = 100)
    private String name;

    @Size(max = 500)
    private String skills;

    @Size(max = 255)
    private String experience;

    @Size(max = 100)
    private String location;

    public static ProfileUpdateForm fromUser(User user) {
        ProfileUpdateForm form = new ProfileUpdateForm();
        form.setName(user.getName());
        form.setSkills(user.getSkills());
        form.setExperience(user.getExperience());
        form.setLocation(user.getLocation());
        return form;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
}
