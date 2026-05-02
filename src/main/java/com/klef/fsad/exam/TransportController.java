package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transport")
@CrossOrigin("*")
public class TransportController 
{
    @Autowired
    private TransportService service;

    // POST → Add Transport
    @PostMapping("/add")
    public String addTransport(@RequestBody Transport transport) 
    {
        if (transport.getTransportId() == 0) 
        {
            return "Transport ID must not be null or 0";
        }
        return service.addTransport(transport);
    }

    // DELETE → Delete Transport
    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id) 
    {
        return service.deleteTransport(id);
    }
}