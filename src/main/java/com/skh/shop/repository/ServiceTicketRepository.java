package com.skh.shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skh.shop.entity.ServiceTicket;

@Repository
public interface ServiceTicketRepository
        extends JpaRepository<ServiceTicket, Long> {

}