package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransportServiceImpl implements TransportService 
{
    @Autowired
    private TransportRepository repository;

    @Override
    public String addTransport(Transport transport) 
    {
        repository.save(transport);
        return "Transport Added Successfully";
    }

    @Override
    public String deleteTransport(int id) 
    {
        repository.deleteById(id);
        return "Transport Deleted Successfully";
    }
}