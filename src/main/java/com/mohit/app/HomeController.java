package com.mohit.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = "text/html")
    public String home() {
        return """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1">
                <title>Jenkins CI/CD DemoApp</title>
                <style>
                  *{box-sizing:border-box}
                  body{margin:0;min-height:100vh;display:flex;align-items:center;justify-content:center;
                       background:#0a1628;font-family:Arial,Helvetica,sans-serif;padding:20px}
                  .card{background:#0f2233;border:1px solid #1b3a52;border-radius:14px;
                        padding:36px 40px;max-width:560px;width:100%;
                        box-shadow:0 18px 40px rgba(0,0,0,.45)}
                  .badge{display:inline-block;background:#0d3b2e;color:#2ee6a8;
                         padding:6px 14px;border-radius:999px;font-size:13px;font-weight:bold}
                  h1{color:#2dd4bf;margin:22px 0 14px;font-size:34px}
                  p{color:#c7d5e8;line-height:1.6;font-size:16px}
                  .pipeline{color:#7dd3fc;font-size:14px;margin-top:26px}
                  .pipeline b{color:#c7d5e8}
                </style>
                </head>
                <body>
                  <main class="card">
                    <span class="badge">Application is running</span>
                    <h1>Jenkins CI/CD DemoApp</h1>
                    <p>This Spring Boot application was built with Maven, packaged with Docker, and is ready to deploy on Kubernetes.</p>
                    <p class="pipeline"><b>Pipeline:</b> GitHub &rarr; Jenkins &rarr; Maven &rarr; SonarQube &rarr; Docker Hub &rarr; Kubernetes</p>
                  </main>
                </body>
                </html>
                """;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "app", "my-k8s-app",
                "owner", "Mohit Gadilohar"
        );
    }
}
