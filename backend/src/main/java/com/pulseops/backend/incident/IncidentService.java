package com.pulseops.backend.incident;

import org.springframework.stereotype.Service;
import java.util.List;

@Service 
public class IncidentService {
    private final IncidentRepository incidentRepository;
    
    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }
}
