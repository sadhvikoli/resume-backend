package com.example.portfolio.service;

import com.example.portfolio.api.resume.SkillRequest;
import com.example.portfolio.db.repository.SkillDao;
import org.jdbi.v3.core.Jdbi;

public class SkillService {

    private final Jdbi jdbi;

    public SkillService(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public void handle(SkillRequest req) {

        jdbi.useTransaction(handle -> {
            SkillDao dao = handle.attach(SkillDao.class);

            switch (req.getAction()) {

                case ADD -> {
                    long categoryId = dao.insertCategory(req.getCategory());
                    insertItems(dao, categoryId, req);
                }

                case UPDATE -> {
                    dao.updateCategory(req.getId(), req.getCategory());
                    dao.deactivateItems(req.getId());
                    insertItems(dao, req.getId(), req);
                }

                case DELETE -> {
                    dao.softDeleteCategory(req.getId());
                    dao.deactivateItems(req.getId());
                }
            }
        });
    }

    private void insertItems(
        SkillDao dao,
        long categoryId,
        SkillRequest req
    ) {
        if (req.getItems() == null) return;

        req.getItems().forEach(
            item -> dao.insertItem(
                categoryId,
                item.getName(),
                item.getLevel()
            )
        );
    }
}
