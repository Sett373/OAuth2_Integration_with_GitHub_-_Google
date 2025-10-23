package edu.cit.deloscientos.leojake.googleOAuthGithubLogin.Controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {
    @GetMapping(value = { "/", "/profile", "/login" })
    public String forwardToIndex() {
        // This will serve the React index.html from static/
        return "forward:/index.html";
    }
}