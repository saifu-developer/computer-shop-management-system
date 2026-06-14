package com.skh.shop.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skh.shop.entity.ServiceTicket;
import com.skh.shop.service.ServiceTicketService;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class ServiceTicketController {

    @Autowired
    private ServiceTicketService serviceTicketService;

    @GetMapping("/tickets")
    public List<ServiceTicket> getAllServiceTickets() {
        return serviceTicketService.getAllServiceTickets();
    }
  
    @GetMapping("/tickets/{id}")
    public ServiceTicket getServiceTicketById(@PathVariable Long id) {
        return serviceTicketService.getServiceTicketById(id);
    }

    @PostMapping("/tickets")
    public ServiceTicket createServiceTicket(
            @RequestBody ServiceTicket ticket) {

        return serviceTicketService.createServiceTicket(ticket);
    }

    @PutMapping("/tickets/{id}")
    public ServiceTicket updateServiceTicket(
            @PathVariable Long id,
            @RequestBody ServiceTicket ticket) {

        return serviceTicketService.updateServiceTicket(id, ticket);
    }

    @DeleteMapping("/tickets/{id}")
    public void deleteServiceTicket(@PathVariable Long id) {
        serviceTicketService.deleteServiceTicket(id);
    }
}