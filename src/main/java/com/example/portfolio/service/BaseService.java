package com.example.portfolio.service;

import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.PortfolioConfiguration;

public abstract class BaseService {

    protected final PortfolioConfiguration configuration;
    protected final Jdbi jdbi;

    protected BaseService(PortfolioConfiguration configuration, Jdbi jdbi) {
        this.configuration = configuration;
        this.jdbi = jdbi;
    }
}
