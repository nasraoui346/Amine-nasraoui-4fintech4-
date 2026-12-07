package tn.esprit.devops;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/api/hello")
    public String hello(@RequestParam(defaultValue = "DevOps") String name) {
        return "Hello " + name + " ! Application déployée via Jenkins CI/CD.";
    }
}
