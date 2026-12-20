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
        try { pod = InetAddress.getLocalHost().getHostName(); } catch (Exception ignored) {}
        return """
                <!DOCTYPE html>
                <html lang="en"><head><meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1">
                <title>AWS All Information - Mohit Gadilohar</title>
                <style>
                *{box-sizing:border-box}body{margin:0;font-family:Arial,sans-serif;background:#f4f8ff;color:#172b4d}
                .hero{background:linear-gradient(120deg,#ff9900,#ec7211);color:#fff;text-align:center;padding:44px 20px}
                .hero img{width:100%%;max-width:920px;height:320px;object-fit:cover;border-radius:18px;margin-top:22px;box-shadow:0 12px 30px rgba(0,0,0,.25)}
                .wrap{max-width:1120px;margin:auto;padding:30px 20px}
                .grid{display:grid;grid-template-columns:repeat(auto-fit,minmax(240px,1fr));gap:20px}
                .card{background:#fff;border-radius:16px;overflow:hidden;box-shadow:0 6px 18px rgba(0,0,0,.08)}
                .card img{width:100%%;height:155px;object-fit:cover}.card div{padding:18px}
                .card h3{margin:0 0 8px;color:#ec7211}.foot{text-align:center;padding:28px;color:#52627a}
                table{width:100%%;border-collapse:collapse;background:#fff;border-radius:12px;overflow:hidden}
                th{background:#0f2a52;color:#fff;padding:12px;text-align:left}td{padding:11px;border-top:1px solid #e2e8f0}
                </style></head><body>
                <section class="hero"><h1>☁️ AWS - All Information</h1>
                <p>Amazon Web Services complete guide by Mohit Gadilohar, Cloud &amp; DevOps Engineer, Pune</p>
                <img src="https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=1200" alt="Cloud network"></section>
                <main class="wrap">
                <h2>What is AWS?</h2>
                <p>AWS is the world's most popular cloud platform with 200+ services for compute, storage, databases, networking, DevOps, security and AI. You pay only for what you use.</p>
                <h2>Core AWS Services</h2><div class="grid">
                <article class="card"><img src="https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=800"><div><h3>🖥️ EC2</h3><p>Virtual servers in the cloud. My favourite service - launch instances, attach security groups, deploy Docker containers.</p></div></article>
                <article class="card"><img src="https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=800"><div><h3>🪣 S3</h3><p>Object storage for files, backups and static websites. Highly durable and scalable.</p></div></article>
                <article class="card"><img src="https://images.unsplash.com/photo-1563986768609-322da13575f3?w=800"><div><h3>⚡ Lambda</h3><p>Serverless functions. Run code without servers, pay only when it runs.</p></div></article>
                <article class="card"><img src="https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800"><div><h3>🌐 VPC</h3><p>Private network in AWS - subnets, route tables, security groups, internet gateway.</p></div></article>
                <article class="card"><img src="https://images.unsplash.com/photo-1558494949-ef010cbdcc31?w=800"><div><h3>🗄️ RDS &amp; DynamoDB</h3><p>RDS for relational databases like MySQL/PostgreSQL. DynamoDB for fast NoSQL data.</p></div></article>
                <article class="card"><img src="https://images.unsplash.com/photo-1544197150-b99a580bb7a8?w=800"><div><h3>🔐 IAM</h3><p>Users, groups, roles and policies - who can access what in your AWS account.</p></div></article>
                <article class="card"><img src="https://images.unsplash.com/photo-1563986768609-322da13575f3?w=800"><div><h3>🐳 ECR &amp; ECS</h3><p>ECR stores Docker images. ECS runs containers without managing servers.</p></div></article>
                <article class="card"><img src="https://images.unsplash.com/photo-1451187580459-43490279c0fa?w=800"><div><h3>🏗️ CloudFormation &amp; Terraform</h3><p>Infrastructure as Code - create AWS resources from YAML/code files, repeatable and safe.</p></div></article>
                </div>
                <h2>AWS Global Infrastructure</h2>
                <table><tr><th>Term</th><th>Meaning</th></tr>
                <tr><td>Region</td><td>Geographic area, example Mumbai (ap-south-1)</td></tr>
                <tr><td>Availability Zone</td><td>Separate data center inside a region</td></tr>
                <tr><td>Edge Location</td><td>CloudFront cache points near users</td></tr></table>
                <h2>Why Students Should Learn AWS</h2>
                <p>Learn by building: EC2 web servers, S3 websites, Docker deployments, Jenkins CI/CD, Terraform infrastructure and serverless apps. Do not wait to be perfect - pick one service, build one project, deploy it, share it.</p>
                </main>
                <footer class="foot"><p>🚀 Deployed with Jenkins + Docker + Kubernetes</p>
                <p><b>Pod:</b> %s | <b>Time:</b> %s | <a href="/health">/health</a></p></footer>
                </body></html>
                """.formatted(pod, LocalDateTime.now());
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "app", "my-k8s-app", "owner", "Mohit Gadilohar");
    }
}
