package com.nutrivida.nutrivida_backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;

// Activa las tareas programadas (@Scheduled), como la que genera los recordatorios de las citas
@Configuration
@EnableScheduling
public class TareasProgramadasConfig {
}
