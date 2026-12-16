package com.pulseops.backend.incident;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController 
public class IncidentController {
    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }
     @GetMapping("/api/incidents")
    public List<Incident> incidents() {
        return incidentService.getAllIncidents();
    }
}
