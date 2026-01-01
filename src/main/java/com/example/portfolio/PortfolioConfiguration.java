package com.example.portfolio;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.dropwizard.core.Configuration;
import io.dropwizard.db.DataSourceFactory;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class PortfolioConfiguration extends Configuration {

    @NotNull
    private String jwtTokenSignature;

    @Valid
    @NotNull
    @JsonProperty("database")
    private DataSourceFactory database = new DataSourceFactory();

    public String getJwtTokenSignature() {
        return jwtTokenSignature;
    }

    @JsonProperty
    public void setJwtTokenSignature(String jwtTokenSignature) {
        this.jwtTokenSignature = jwtTokenSignature;
    }

    public DataSourceFactory getDataSourceFactory() {
        return database;
    }
}
