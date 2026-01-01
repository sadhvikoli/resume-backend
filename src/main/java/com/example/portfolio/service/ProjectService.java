package com.example.portfolio.service;

import com.example.portfolio.api.resume.ProjectRequest;
import com.example.portfolio.db.repository.ProjectDao;
import com.example.portfolio.db.repository.ProjectRow;
import org.jdbi.v3.core.Jdbi;

public class ProjectService {

    private final Jdbi jdbi;

    public ProjectService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public void handle(ProjectRequest req) {

        jdbi.useTransaction(handle -> {
            ProjectDao dao = handle.attach(ProjectDao.class);

            switch (req.getAction()) {

                case ADD -> {
                    ProjectRow row = map(req);
                    long projectId = dao.insert(row);
                    insertTech(dao, projectId, req);
                }

                case UPDATE -> {
                    ProjectRow row = map(req);
    row.setId(req.getId());
                    dao.update(row);

                    dao.deactivateTech(req.getId());
                    insertTech(dao, req.getId(), req);
                }

                case DELETE -> {
                    dao.softDelete(req.getId());
                    dao.deactivateTech(req.getId());
                }
            }
        });
    }

    private void insertTech(ProjectDao dao, long projectId, ProjectRequest req) {
        if (req.getTech() == null) return;

        req.getTech().forEach(
            tech -> dao.insertTech(projectId, tech)
        );
    }

private ProjectRow map(ProjectRequest req) {
    ProjectRow row = new ProjectRow();
    row.setTitle(req.getTitle());
    row.setShortDesc(req.getShortDesc());
    row.setDescription(req.getDescription());
    row.setGithubUrl(req.getGithub());
    row.setLiveUrl(req.getLive());
    return row;
}

}
