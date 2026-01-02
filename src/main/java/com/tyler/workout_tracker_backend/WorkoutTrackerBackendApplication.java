package com.tyler.workout_tracker_backend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class WorkoutTrackerBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(WorkoutTrackerBackendApplication.class, args);
	}

}
