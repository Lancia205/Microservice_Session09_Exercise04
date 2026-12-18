package com.example.doctorservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
public class DoctorController {

    @GetMapping("/api/v1/doctors/schedule")
    public String getDoctorSchedule() {
        return "Doctor Service: Lich truc bac si hom nay!";
    }
    @GetMapping("/api/v1/doctors/search")
    @RateLimiter(name = "searchDoctorLimit")
    public String searchDoctor(@RequestParam String name) {
        return "Ket qua tim kiem bac si voi tu khoa: " + name;
    }
}