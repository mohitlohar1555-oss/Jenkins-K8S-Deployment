package com.mohit.app;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;
import java.time.LocalDateTime;
import java.util.Map;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = "text/html")
    public String home() {
        String pod = "unknown";
        try {
            pod = InetAddress.getLocalHost().getHostName();
        } catch (Exception ignored) {
            // hostname not available, keep "unknown"
        }
        return """
                <!DOCTYPE html>
                <html>
                <head><title>My K8S App</title></head>
                <body style="font-family:Arial,sans-serif;text-align:center;margin-top:60px;background:#f4f8ff;">
                  <h1 style="color:#1a56db;">Hello from Mohit Gadilohar</h1>
                  <h2>Jenkins + Kubernetes Deployment</h2>
                  <p>App is running successfully.</p>
                  <p><b>Pod / Host:</b> %s</p>
                  <p><b>Time:</b> %s</p>
                  <p>Health check: <a href="/health">/health</a></p>
                </body>
                </html>
                """.formatted(pod, LocalDateTime.now());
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
