package com.skh.shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skh.shop.entity.TicketAssignment;

@Repository
public interface TicketAssignmentRepository
        extends JpaRepository<TicketAssignment, Long> {

}