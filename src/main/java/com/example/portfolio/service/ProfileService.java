package com.example.portfolio.service;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.api.ProfileResponse;
import com.example.portfolio.api.profile.ProfileRequest;
import com.example.portfolio.db.model.Profile;
import com.example.portfolio.db.repository.ProfileDao;

public class ProfileService {

    private final ProfileDao dao;

    public ProfileService(Jdbi jdbi) {
        this.dao = jdbi.onDemand(ProfileDao.class);
    }

    public ProfileResponse getProfile() {

        Profile p = dao.getProfile();
        if (p == null) return null;

        ProfileResponse r = new ProfileResponse();
        r.setName(p.getName());
        r.setHeadline(p.getHeadline());
        r.setIntro(p.getIntro());

        r.setEmail(p.getEmail());
        r.setGithub(p.getGithubUrl());
        r.setLinkedin(p.getLinkedinUrl());
        r.setLocation(p.getLocation());
        r.setPhoto(p.getPhotoUrl());

        return r;
    }

    public void update(ProfileRequest req) {
        dao.update(
            req.getName(),
            req.getHeadline(),
            req.getIntro(),
            req.getEmail(),
            req.getGithub(),
            req.getLinkedin(),
            req.getLocation(),
            req.getPhoto()
        );
    }
}
