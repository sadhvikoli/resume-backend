package com.example.portfolio;

import io.dropwizard.core.Application;
import io.dropwizard.core.setup.Environment;
import io.dropwizard.jdbi3.JdbiFactory;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import org.jdbi.v3.core.Jdbi;

import com.example.portfolio.controller.AdminController;
import com.example.portfolio.controller.AuthController;
import com.example.portfolio.controller.CertificationController;
import com.example.portfolio.controller.EducationController;
import com.example.portfolio.controller.ExperienceController;
import com.example.portfolio.controller.ProfileAdminController;
import com.example.portfolio.controller.ProfileController;
import com.example.portfolio.controller.ProjectController;
import com.example.portfolio.controller.ResumeController;
import com.example.portfolio.controller.SkillController;
import com.example.portfolio.filter.CorsFilter;
import com.example.portfolio.filter.PreflightFilter;
import com.example.portfolio.security.JwtAuthFilter;
import com.example.portfolio.security.JwtUtil;

public class PortfolioApplication extends Application<PortfolioConfiguration> {

    public static void main(String[] args) throws Exception {
        new PortfolioApplication().run(args);
    }

    @Override
    public void run(PortfolioConfiguration config, Environment env) {

        Jdbi jdbi = new JdbiFactory()
            .build(env, config.getDataSourceFactory(), "mysql");

        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();

        JwtUtil jwtUtil = new JwtUtil(config.getJwtTokenSignature());

        // ✅ REGISTER FILTER FIRST
        env.jersey().register(new JwtAuthFilter(jwtUtil));

        env.jersey().register(new CorsFilter());
        env.jersey().register(new AuthController(config, validator, jdbi));
        env.jersey().register(new AdminController());
        env.jersey().register(new ResumeController(config, validator, jdbi));
env.jersey().register(new CorsFilter());
env.jersey().register(new ProfileController(config, validator, jdbi));
env.jersey().register(new CertificationController(config, validator, jdbi));
env.jersey().register(new PreflightFilter());
env.jersey().register(new EducationController(config, validator, jdbi));
env.jersey().register(new ExperienceController(config, validator, jdbi));
env.jersey().register(new ProjectController(config, validator, jdbi));
env.jersey().register(new SkillController(config, validator, jdbi));
env.jersey().register(new ProfileAdminController(config, validator, jdbi));

    }
}
