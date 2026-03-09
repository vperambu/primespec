
package ai.primespec.web.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "site")
public class SiteProperties {
    private String name = "PrimeSpecAI";
    private String tagline = "Craft reliable AI, one test at a time. From prompts to production — confidently.";
    /** Optional: set to https://primespec.ai in prod */
    private String url = "";
    /** Temporary contact until domain email is ready */
    private String brandEmail = "vperambup8@gmail.com";

    // Gumroad placeholders
    private String gumroadRestAssured = "https://gumroad.com/l/primespecai-rest-assured-pro";
    private String gumroadSelenium = "https://gumroad.com/l/primespecai-selenium-suite";
    private String gumroadPlaywright = "https://gumroad.com/l/primespecai-playwright-starter";
    private String gumroadLlmEval = "https://gumroad.com/l/primespecai-llm-eval";

    // getters/setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTagline() { return tagline; }
    public void setTagline(String tagline) { this.tagline = tagline; }
    public String getUrl() { return url; }
    public void setUrl(String url) { this.url = url; }
    public String getBrandEmail() { return brandEmail; }
    public void setBrandEmail(String brandEmail) { this.brandEmail = brandEmail; }
    public String getGumroadRestAssured() { return gumroadRestAssured; }
    public void setGumroadRestAssured(String gumroadRestAssured) { this.gumroadRestAssured = gumroadRestAssured; }
    public String getGumroadSelenium() { return gumroadSelenium; }
    public void setGumroadSelenium(String gumroadSelenium) { this.gumroadSelenium = gumroadSelenium; }
    public String getGumroadPlaywright() { return gumroadPlaywright; }
    public void setGumroadPlaywright(String gumroadPlaywright) { this.gumroadPlaywright = gumroadPlaywright; }
    public String getGumroadLlmEval() { return gumroadLlmEval; }
    public void setGumroadLlmEval(String gumroadLlmEval) { this.gumroadLlmEval = gumroadLlmEval; }
}
