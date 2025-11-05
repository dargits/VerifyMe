package moewage.com.isme.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/keep-on")
public class KeepOn {
    @GetMapping("")
    public App keepOnRender() {
        return new App("Verify me", "Shydev", "https://github.com/dargits", "Dịch vụ xác thực otp qua mail", "1.2");
    }
    
    class App{
        public String name;
        public String developedby;
        public String github;
        public String description;
        public String version;

        public App(String name, String developedby, String github, String description, String version) {
            this.name = name;
            this.developedby = developedby;
            this.github = github;
            this.description = description;
            this.version = version;
        }
    }
}
