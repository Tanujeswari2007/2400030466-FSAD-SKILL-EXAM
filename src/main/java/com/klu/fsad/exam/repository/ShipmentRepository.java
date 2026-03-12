package com.klu.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.exam.model.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Integer>
{

}