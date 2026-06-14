package com.skh.shop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skh.shop.entity.TicketAssignment;
import com.skh.shop.repository.TicketAssignmentRepository;

@Service
public class TicketAssignmentService {

    @Autowired
    private TicketAssignmentRepository ticketAssignmentRepository;

    public List<TicketAssignment> getAllAssignments() {
        return ticketAssignmentRepository.findAll();
    }

    public TicketAssignment getAssignmentById(Long id) {
        return ticketAssignmentRepository.findById(id).orElse(null);
    }

    public TicketAssignment createAssignment(
            TicketAssignment assignment) {

        return ticketAssignmentRepository.save(assignment);
    }

    public TicketAssignment updateAssignment(
            Long id,
            TicketAssignment updatedAssignment) {

        TicketAssignment existingAssignment =
                ticketAssignmentRepository.findById(id).orElse(null);

        if (existingAssignment != null) {

            existingAssignment.setTicketId(
                    updatedAssignment.getTicketId());

            existingAssignment.setTechnicianId(
                    updatedAssignment.getTechnicianId());

            return ticketAssignmentRepository.save(
                    existingAssignment);
        }

        return null;
    }

    public void deleteAssignment(Long id) {
        ticketAssignmentRepository.deleteById(id);
    }
}