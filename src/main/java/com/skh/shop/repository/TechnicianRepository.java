package com.skh.shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skh.shop.entity.Technician;
@Repository
public interface TechnicianRepository extends JpaRepository<Technician , Long> {

}