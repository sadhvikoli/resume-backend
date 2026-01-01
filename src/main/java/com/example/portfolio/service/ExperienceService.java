package com.example.portfolio.service;

import org.jdbi.v3.core.Jdbi;
import com.example.portfolio.api.resume.ExperienceRequest;
import com.example.portfolio.db.repository.ExperienceDao;

public class ExperienceService {

    private final ExperienceDao dao;

    public ExperienceService(Jdbi jdbi) {
        this.dao = new ExperienceDao(jdbi);
    }

    public void handle(ExperienceRequest r) {

        switch (r.getAction()) {

            case ADD -> dao.insert(
                r.getRole(),
                r.getCompany(),
                r.getDuration(),
                r.getMainDescription(),
                r.getPoints()
            );

            case UPDATE -> dao.update(
                r.getId(),
                r.getRole(),
                r.getCompany(),
                r.getDuration(),
                r.getMainDescription(),
                r.getPoints()
            );

            case DELETE -> dao.delete(r.getId());

            default -> throw new IllegalArgumentException("Invalid action");
        }
    }
}
