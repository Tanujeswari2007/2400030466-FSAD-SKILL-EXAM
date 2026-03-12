package com.klu.fsad.exam.service;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.fsad.exam.model.Shipment;
import com.klu.fsad.exam.repository.ShipmentRepository;

@Service
public class ShipmentService
{
    @Autowired
    private ShipmentRepository shipmentRepository;
    public Shipment addShipment(Shipment shipment)
    {
        return shipmentRepository.save(shipment);
    }
    public Shipment updateShipment(int id, Shipment shipment)
    {
        Optional<Shipment> obj = shipmentRepository.findById(id);

        if(obj.isPresent())
        {
            Shipment s = obj.get();

            s.setName(shipment.getName());
            s.setDate(shipment.getDate());
            s.setStatus(shipment.getStatus());
            s.setSource(shipment.getSource());
            s.setDestination(shipment.getDestination());

            return shipmentRepository.save(s);
        }

        return null;
    }
}