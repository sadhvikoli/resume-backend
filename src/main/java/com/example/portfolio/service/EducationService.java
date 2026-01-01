package com.example.portfolio.service;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.api.resume.EducationRequest;
import com.example.portfolio.db.repository.EducationDao;

public class EducationService {

    private final Jdbi jdbi;

    public EducationService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public void handle(EducationRequest req) {

        jdbi.useTransaction(handle -> {
            EducationDao dao = handle.attach(EducationDao.class);

            switch (req.getAction()) {

                case ADD -> {
                    Long id = dao.insertEducation(
                        req.getDegree(),
                        req.getInstitution(),
                        req.getYear()
                    );
                    insertPoints(dao, id, req);
                }

                case UPDATE -> {
                    dao.updateEducation(
                        req.getId(),
                        req.getDegree(),
                        req.getInstitution(),
                        req.getYear()
                    );
                    dao.deactivatePoints(req.getId());
                    insertPoints(dao, req.getId(), req);
                }

                case DELETE -> {
                    dao.softDeleteEducation(req.getId());
                    dao.deactivatePoints(req.getId());
                }
            }
        });
    }

    private void insertPoints(
        EducationDao dao,
        Long educationId,
        EducationRequest req
    ) {
        if (req.getPoints() == null) return;
        req.getPoints().forEach(p ->
            dao.insertPoint(educationId, p)
        );
    }
}
