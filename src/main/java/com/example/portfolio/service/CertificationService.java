package com.example.portfolio.service;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.api.resume.CertificationRequest;
import com.example.portfolio.api.enums.CrudAction;
import com.example.portfolio.db.repository.CertificationDao;

import jakarta.ws.rs.BadRequestException;

public class CertificationService {

    private final CertificationDao dao;

    public CertificationService(Jdbi jdbi) {
        this.dao = jdbi.onDemand(CertificationDao.class);
    }

    public void handle(CertificationRequest req) {

        if (req.getAction() == CrudAction.ADD) {
            dao.insert(
                req.getTitle(),
                req.getPlatform(),
                req.getYear(),
                req.getImage(),
                req.getVerify()
            );
            return;
        }

        if (req.getId() == null) {
            throw new BadRequestException("ID is required for UPDATE / DELETE");
        }

        if (req.getAction() == CrudAction.UPDATE) {
            dao.update(
                req.getId(),
                req.getTitle(),
                req.getPlatform(),
                req.getYear(),
                req.getImage(),
                req.getVerify()
            );
            return;
        }

        if (req.getAction() == CrudAction.DELETE) {
            dao.delete(req.getId());
            return;
        }

        throw new BadRequestException("Unsupported action");
    }
}
