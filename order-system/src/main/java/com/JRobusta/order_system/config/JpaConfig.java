package com.JRobusta.order_system.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@EnableJpaRepositories(basePackages = "com.JRobusta.order_system.module.*.repository")
public class JpaConfig {
}

