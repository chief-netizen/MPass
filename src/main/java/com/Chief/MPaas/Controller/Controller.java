package com.Chief.MPaas.Controller;

import com.Chief.MPaas.Services.DockerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
public class Controller {
    DockerService dockerService;

    public Controller(DockerService dockerService) {
        this.dockerService = dockerService;
    }

    @PostMapping("/deployContainer")
    public CompletableFuture<String> deployContainer(@RequestParam("imageName") String imageName) throws InterruptedException {
        return dockerService.deployContainer(imageName);
    }
}
