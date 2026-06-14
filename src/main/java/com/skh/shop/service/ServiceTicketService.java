package com.skh.shop.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skh.shop.entity.ServiceTicket;
import com.skh.shop.repository.ServiceTicketRepository;

@Service
public class ServiceTicketService {

    @Autowired
    private ServiceTicketRepository serviceTicketRepository;

    public List<ServiceTicket> getAllServiceTickets() {
        return serviceTicketRepository.findAll();
    }
    public ServiceTicket getServiceTicketById(Long id) {
        return serviceTicketRepository.findById(id).orElse(null);
    }

    public ServiceTicket createServiceTicket(ServiceTicket ticket) {
        return serviceTicketRepository.save(ticket);
    }

    public ServiceTicket updateServiceTicket(Long id, ServiceTicket updatedTicket) {

        ServiceTicket existingTicket =
                serviceTicketRepository.findById(id).orElse(null);

        if(existingTicket != null) {
            existingTicket.setCustomerId(updatedTicket.getCustomerId());
            existingTicket.setDeviceName(updatedTicket.getDeviceName());
            existingTicket.setSerialNumber(updatedTicket.getSerialNumber());
            existingTicket.setIssueDescription(updatedTicket.getIssueDescription());
            existingTicket.setStatus(updatedTicket.getStatus());
            existingTicket.setEstimatedCost(updatedTicket.getEstimatedCost());

            return serviceTicketRepository.save(existingTicket);
        }

        return null;
    }

    public void deleteServiceTicket(Long id) {
        serviceTicketRepository.deleteById(id);
    }
}