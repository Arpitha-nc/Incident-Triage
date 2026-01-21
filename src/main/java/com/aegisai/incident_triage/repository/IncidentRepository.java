package com.aegisai.incident_triage.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aegisai.incident_triage.model.Incident;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

}
