package com.example.demo.controller;


import com.example.demo.service.UpstoxService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/upstox")
public class UpstoxController {
@Autowired
    private  UpstoxService upstoxService;



    @GetMapping("/info")
    public String getUpstoxDetails() {

        System.out.println("------------------------------------------");
        UpstoxService s=new UpstoxService();
        System.out.println(s.getUpstoxInfo());
        return upstoxService.getUpstoxInfo();


    }

}
