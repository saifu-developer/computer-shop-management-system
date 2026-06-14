package com.skh.shop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.skh.shop.entity.TicketAssignment;
import com.skh.shop.service.TicketAssignmentService;

@RestController
public class TicketAssignmentController {

    @Autowired
    private TicketAssignmentService ticketAssignmentService;

    @GetMapping("/assignments")
    public List<TicketAssignment> getAllAssignments() {
        return ticketAssignmentService.getAllAssignments();
    }

    @GetMapping("/assignments/{id}")
    public TicketAssignment getAssignmentById(
            @PathVariable Long id) {

        return ticketAssignmentService.getAssignmentById(id);
    }

    @PostMapping("/assignments")
    public TicketAssignment createAssignment(
            @RequestBody TicketAssignment assignment) {

        return ticketAssignmentService.createAssignment(assignment);
    }

    @PutMapping("/assignments/{id}")
    public TicketAssignment updateAssignment(
            @PathVariable Long id,
            @RequestBody TicketAssignment assignment) {

        return ticketAssignmentService.updateAssignment(
                id, assignment);
    }

    @DeleteMapping("/assignments/{id}")
    public void deleteAssignment(
            @PathVariable Long id) {

        ticketAssignmentService.deleteAssignment(id);
    }
}