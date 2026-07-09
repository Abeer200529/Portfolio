package org.portfolio2.controller;

import org.portfolio2.model.Education;
import org.portfolio2.model.Experience;
import org.portfolio2.model.Project;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("name", "Abeer Agarwal");
        model.addAttribute("tagline", "Software Engineer");

        model.addAttribute("projects", List.of(
                new Project(
                        "library-management-system",
                        "Library Management System",
                        "A web-based system to automate book inventory and issue/return operations.",
                        "Java,Spring Boot,MySQL,Thymeleaf"
                ),
                new Project(
                        "hostel-room-allocation",
                        "Hostel Room Allocation",
                        "A Java GUI app managing hostel room allocation using arrays and queues",
                        "Java,DSA,GUI"
                ),
                new Project(
                        "portfolio-website",
                        "Portfolio website",
                        "A personal portfolio site built with Spring Boot and Thymeleaf to showcase projects and experience, with server-rendered templates and a custom-designed UI.",
                        "Java,Spring Boot and Thymeleaf"
                )
        ));

        model.addAttribute("experiences", List.of(
                new Experience(
                        "Backend AI Engineering Intern",
                        "FlyRank Corp.",
                        "July 2026 – August 2026",
                        "Building APIs and infrastructure for AI-powered applications."
                ),
                new Experience(
                        "Java Domain Member",
                        "E-Lab, KIIT University",
                        "February 2026 – Present",
                        "Focused on Java, DSA, and OOP through peer coding initiatives."
                )
        ));
        model.addAttribute("aboutText", "Pre-final year CSE student at KIIT with a focus on Backend AI Engineering and Java development. Passionate about building scalable systems, implementing efficient data structures, and solving real-world problems through collaborative software engineering.");
        model.addAttribute("educations", List.of(
                new Education(
                        "B.Tech|CSE",
                        "Kalinga Industrial Institute Of Technology Bhubaneswar,Odisha",
                        "2024-2028",
                        "7.95"
                ),
                new Education(
                        "Intermediate|PCM",
                        "St. Mary's School Sambhal,Uttar Pradesh",
                        "2024",
                        "73%"
                ),
                new Education(
                        "High School",
                        "St. Mary's School Sambhal,Uttar Pradesh",
                        "2022",
                        "86%"
                )
        ));
        model.addAttribute("languages", List.of("Java", "C", "SQL", "HTML", "CSS"));
        model.addAttribute("tools", List.of("VS Code", "Postman", "IntelliJ IDEA", "Maven"));
        model.addAttribute("techs", List.of("Spring Boot", "Linux", "GitHub", "WordPress"));
        model.addAttribute("achievements", List.of(
                "Software Engineering Job Simulation - JPMorgan Chase & Co. (Forage)",
                "Star Performer - JOFFEE 3.0 (E-Labs, KIIT University) - Java Programming",
                "Participant - CAPTCHA: Machine Learning & Turing Challenge",
                "Participant - Automatrix 2.0 - Workshop on Agentic AI",
                "AIR: 2239 - AINCAT 2026 (Naukri Campus Aptitude Test)",
                "Participant – Leetverse Level 1 – Structured Programming and Problem Solving in Data Structures",
                "Participant – Leetverse Level 2 – Structured Programming and Problem Solving in Data Structures"
        ));
        return "index";
    }
}