
package ai.primespec.web.web;

import ai.primespec.web.config.SiteProperties;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
public class SitemapController {
    private final SiteProperties site;

    public SitemapController(SiteProperties site) {
        this.site = site;
    }

    @GetMapping(value = "/sitemap.xml", produces = MediaType.APPLICATION_XML_VALUE)
    public String sitemap(HttpServletRequest req) {
        String base = ((site.getUrl() != null) && !site.getUrl().isEmpty()) ? site.getUrl() : (req.getScheme() + "://" + req.getServerName() + (((req.getServerPort() == 80) || (req.getServerPort() == 443)) ? "" : (":" + req.getServerPort())));
        String[] paths = {"", "products", "services", "about", "contact", "rest-assured", "selenium", "playwright", "llm-eval"};
        String now = Instant.now().toString();
        StringBuilder sb = new StringBuilder();
       /* sb.append("<?xml version=" 1.0 UTF-8"?>");
        sb.append("<urlset xmlns="http://www.sitemaps.org/schemas/sitemap/0.9").append(">");*/
        for (String p : paths) {
            String loc = base + "/" + p;
            if (loc.endsWith("//")) loc = loc.substring(0, loc.length() - 1);
            sb.append("  <url><loc").append(">")
                    .append(loc)
                    .append("</loc><lastmod>").append(now).append("</lastmod></url> ");
        }
        sb.append("</urlset>");
        return sb.toString();
    }
}
