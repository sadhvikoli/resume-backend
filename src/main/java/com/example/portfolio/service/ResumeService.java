package com.example.portfolio.service;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.api.ResumeResponse;
import com.example.portfolio.api.resume.*;
import com.example.portfolio.db.model.*;
import com.example.portfolio.db.repository.ResumeDao;

public class ResumeService {

    private final ResumeDao dao;

    public ResumeService(Jdbi jdbi) {
        this.dao = jdbi.onDemand(ResumeDao.class);
    }

    public ResumeResponse getResume() {

        ResumeResponse r = new ResumeResponse();

        /* ---------------- EDUCATION ---------------- */
        r.setEducation(
            dao.getEducation().stream().map(e -> {
                EducationResponse er = new EducationResponse();
                er.setId(e.getEducationId());
                er.setDegree(e.getDegree());
                er.setInstitution(e.getInstitution());
                er.setYear(e.getYearRange());

                EducationResponse.Description d =
                    new EducationResponse.Description();
                d.setPoints(
                    e.getPoints().stream()
                        .map(EducationPoints::getPoint)
                        .toList()
                );

                er.setDescription(d);
                return er;
            }).toList()
        );

        /* ---------------- EXPERIENCE ---------------- */
        r.setExperience(
            dao.getExperience().stream().map(e -> {
                ExperienceResponse ex = new ExperienceResponse();
                ex.setId(e.getExperienceId());
                ex.setRole(e.getRole());
                ex.setCompany(e.getCompany());
                ex.setDuration(e.getDuration());

                ExperienceResponse.Description d =
                    new ExperienceResponse.Description();
                d.setMain(e.getDescription());
                d.setPoints(
                    e.getItems().stream()
                        .map(ExperiencePoints::getPoint)
                        .toList()
                );

                ex.setDescription(d);
                return ex;
            }).toList()
        );

        /* ---------------- SKILLS ---------------- */
        r.setSkills(dao.getSkillCategories());

        /* ---------------- PROJECTS ---------------- */
        /* ---------------- PROJECTS ---------------- */
r.setProjects(
    dao.getProjects().stream().map(p -> {
        ProjectResponse pr = new ProjectResponse();
        pr.setId(p.getProjectId());
        pr.setTitle(p.getTitle());
        pr.setShortDesc(p.getShortDesc());
        pr.setDescription(p.getDescription());
        pr.setTech(p.getTech());          // ✅ use tech from reducer
        pr.setGithub(p.getGithub());      // ✅ FIX
        pr.setLive(p.getLive());          // ✅ FIX
        return pr;
    }).toList()
);

        /* ---------------- CERTIFICATIONS ---------------- */
        r.setCertifications(
            dao.getCertifications().stream().map(c -> {
                CertificationResponse cr = new CertificationResponse();
                cr.setId(c.getId());
                cr.setTitle(c.getTitle());
                cr.setPlatform(c.getPlatform());
                cr.setYear(c.getYear());
                cr.setImage(c.getImageUrl());
                cr.setVerify(c.getVerifyUrl());
                return cr;
            }).toList()
        );

        return r;
    }
}
