package com.abhishek;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
@Controller
public class StartApplication {

    @GetMapping("/")
    public String index(final Model model) {

        model.addAttribute("title",
                "I have successfully built a Spring Boot application using Maven");

        model.addAttribute("msg",
                "This application is deployed onto Kubernetes using Argo CD");

        // Additional Information
        model.addAttribute("environment", "Production");
        model.addAttribute("version", "v1.0.0");

        model.addAttribute("pipeline",
                "Jenkins → Maven → Docker → Kubernetes → Argo CD");

        model.addAttribute("monitoring",
                "Prometheus and Grafana are configured for monitoring and observability");

        model.addAttribute("gitops",
                "GitOps workflow enabled with Argo CD for automated deployments");

        model.addAttribute("containerization",
                "Application containerized using Docker");

        model.addAttribute("author",
                "Bhavith Reddy");

        return "index";
    }

    public static void main(String[] args) {
        SpringApplication.run(StartApplication.class, args);
    }
}