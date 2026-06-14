package com.skh.shop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skh.shop.entity.Technician;
import com.skh.shop.service.TechnicianService;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class TechnicianController {

    @Autowired
    private TechnicianService technicianService;

    @GetMapping("/technicians")
    public List<Technician> getAllTechnicians() {
        return technicianService.getAllTechnicians();
    }
    @GetMapping("/technicians/{id}")
    public Technician getTechnicianById(@PathVariable Long id) {
        return technicianService.getTechnicianById(id);
    }

    @PostMapping("/technicians")
    public Technician addTechnician(@RequestBody Technician technician) {
        return technicianService.addTechnician(technician);
    }

    @PutMapping("/technicians/{id}")
    public Technician updateTechnician(@PathVariable Long id,
                                       @RequestBody Technician technician) {
        return technicianService.updateTechnician(id, technician);
    }

    @DeleteMapping("/technicians/{id}")
    public String deleteTechnician(@PathVariable Long id) {
        technicianService.deleteTechnician(id);
        return "Technician deleted successfully";
    }
}