
package ai.primespec.web.web;

import ai.primespec.web.config.SiteProperties;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {
    private final SiteProperties site;
    public PageController(SiteProperties site){ this.site = site; }

    private void common(Model model, HttpServletRequest req, String title, String desc){
        String base = site.getUrl()!=null && !site.getUrl().isEmpty() ? site.getUrl() : req.getScheme()+"://"+req.getServerName()+ (req.getServerPort()==80||req.getServerPort()==443?"":":"+req.getServerPort());
        String canonical = base + req.getRequestURI();
        model.addAttribute("site", site);
        model.addAttribute("title", title);
        model.addAttribute("desc", desc);
        model.addAttribute("canonical", canonical.replace("index", ""));
    }

    @GetMapping({"/", "/index", "/index.html"})
    public String home(Model model, HttpServletRequest req){
        common(model, req, "Home", "PrimeSpecAI builds Azure-blue, AI‑accelerated QA frameworks and LLM‑aware evaluation.");
        return "index";
    }
    @GetMapping("/products")
    public String products(Model model, HttpServletRequest req){
        common(model, req, "Products", "PrimeSpecAI products: REST Assured Pro, Selenium Suite, Playwright Starter, LLM Eval + RAG.");
        return "products";
    }
    @GetMapping("/services")
    public String services(Model model, HttpServletRequest req){
        common(model, req, "Services", "Jumpstart, AI QA Enablement, Monthly QA Partner.");
        return "services";
    }
    @GetMapping("/about")
    public String about(Model model, HttpServletRequest req){
        common(model, req, "About", "PrimeSpecAI helps teams ship reliable AI features with automation frameworks and LLM/RAG evaluation.");
        return "about";
    }
    @GetMapping("/contact")
    public String contact(Model model, HttpServletRequest req){
        common(model, req, "Contact", "Contact PrimeSpecAI for products, services, and support.");
        return "contact";
    }
    @GetMapping("/rest-assured")
    public String restAssured(Model model, HttpServletRequest req){
        common(model, req, "REST Assured Pro", "Contract‑first, OpenAPI validation, SLO/security checks, optional AI policies.");
        return "rest-assured";
    }
    @GetMapping("/selenium")
    public String selenium(Model model, HttpServletRequest req){
        common(model, req, "Selenium Suite", "Parallel TestNG, Azure DevOps matrix, Docker image, Allure reports.");
        return "selenium";
    }
    @GetMapping("/playwright")
    public String playwright(Model model, HttpServletRequest req){
        common(model, req, "Playwright + TypeScript", "POM, env configs, reporters, API+UI examples, CI ready.");
        return "playwright";
    }
    @GetMapping("/llm-eval")
    public String llmEval(Model model, HttpServletRequest req){
        common(model, req, "LLM Eval + RAG", "BLEU/ROUGE/BERTScore + judge + RAG recall/precision/faithfulness.");
        return "llm-eval";
    }
}
