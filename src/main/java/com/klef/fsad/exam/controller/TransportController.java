  package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;

@RestController
public class TransportController 
{
    @Autowired
    private TransportService service;

    // POST - Add Transport
    @PostMapping("/addtransport")
    public String addTransport(@RequestBody Transport t)
    {
        return service.addTransport(t);
    }

    // DELETE - Delete Transport
    @DeleteMapping("/deletetransport/{id}")
    public String deleteTransport(@PathVariable int id)
    {
        return service.deleteTransport(id);
    }

    // GET - Test API in browser
    @GetMapping("/addtransport")
    public String test()
    {
        return "API working";
    }
}