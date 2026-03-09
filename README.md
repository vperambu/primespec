
# PrimeSpecAI Website — Spring Boot (Maven, Thymeleaf)

Azure‑blue themed company site you can run locally with **Spring Boot**, edit in **IntelliJ**, and deploy anywhere.

## Requirements
- Java 17+
- Maven 3.9+

## Run locally
```bash
mvn spring-boot:run
# open http://localhost:8080
```

## Build a runnable jar
```bash
mvn clean package
java -jar target/primespecai-web-1.0.0.jar
```

## Import in IntelliJ IDEA
1. **File → New → Project from Existing Sources**
2. Select this folder’s `pom.xml`
3. Finish → wait for dependencies → Run `PrimeSpecAiApplication` main class

## Customize (no code changes needed)
- **Brand email**: set at runtime using env var `SITE_BRAND_EMAIL`
- **Public domain**: set `SITE_URL` (e.g., `https://primespec.ai`) for correct canonical tags & sitemap

You can override any property from `application.yml` via environment variables using Spring Boot relaxed binding, e.g.:
```bash
SITE_URL=https://primespec.ai SITE_BRAND_EMAIL=vprasad@primespec.ai SITE_GUMROAD_REST-ASSURED=https://gumroad.com/l/your-real-link SITE_GUMROAD_SELENIUM=https://gumroad.com/l/your-real-link SITE_GUMROAD_PLAYWRIGHT=https://gumroad.com/l/your-real-link SITE_GUMROAD_LLM-EVAL=https://gumroad.com/l/your-real-link java -jar target/primespecai-web-1.0.0.jar
```

> Tip: you can also pass them as JVM args: `--site.url=... --site.brand-email=...`

## Add a new framework/product page
1. Duplicate any page in `src/main/resources/templates/` (e.g., `rest-assured.html`) → `my-framework.html`
2. Add a new mapping in `PageController` (e.g., `@GetMapping("/my-framework")` returning `"my-framework"`)
3. Add a card in `products.html` linking to `/my-framework`
4. Rebuild & run: `mvn spring-boot:run`

## Generate sitemap (optional)
Sitemap is served dynamically from `/sitemap.xml`. If you want a static file for SEO, you can curl it and save:
```bash
curl -s http://localhost:8080/sitemap.xml > sitemap.xml
```

## Deploy options
- Heroku / Render / Azure App Service / any VM: run the jar
- On-prem: keep as a service with `systemd` or Docker

