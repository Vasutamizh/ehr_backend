package com.project.controller;


import org.springframework.web.bind.annotation.*;

import com.project.models.PatientRecord;
import com.project.service.PatientRecordService;


@RestController
@RequestMapping("/patients")
@CrossOrigin(origins = "*")
public class PatientRecordController {

    private final PatientRecordService patientRecordService;

    public PatientRecordController(PatientRecordService patientRecordService) {
        this.patientRecordService = patientRecordService;
    }

    @PostMapping("/add")
    public PatientRecord add(@RequestParam Long patientId,
                             @RequestParam String data,
                             @RequestParam String username) throws Exception {
        return patientRecordService.saveRecord(patientId, data, username);
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id,
                       @RequestParam String username) throws Exception {
        return patientRecordService.viewRecord(id, username);
    }
}

