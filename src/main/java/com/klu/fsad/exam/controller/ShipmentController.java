package com.klu.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.fsad.exam.model.Shipment;
import com.klu.fsad.exam.service.ShipmentService;

@RestController
@RequestMapping("/shipment")
public class ShipmentController
{
    @Autowired
    private ShipmentService shipmentService;

    @PostMapping("/add")
    public Shipment addShipment(@RequestBody Shipment shipment)
    {
        return shipmentService.addShipment(shipment);
    }

    @PutMapping("/update/{id}")
    public Shipment updateShipment(@PathVariable int id,
                                   @RequestBody Shipment shipment)
    {
        return shipmentService.updateShipment(id, shipment);
    }
}