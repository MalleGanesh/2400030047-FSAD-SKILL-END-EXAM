package com.klef.fsad.exam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.repository.TransportRepository;

@Service
public class TransportService 
{
    @Autowired
    private TransportRepository repo;

    public String addTransport(Transport t)
    {
        if(t.getTransportId()==null)
            return "Transport ID must not be null";

        repo.save(t);
        return "Transport Added Successfully";
    }

    public String deleteTransport(int id)
    {
        if(repo.existsById(id))
        {
            repo.deleteById(id);
            return "Transport Deleted Successfully";
        }

        return "Transport ID Not Found";
    }
}