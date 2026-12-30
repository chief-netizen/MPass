package com.Chief.MPaas.Controller;

import com.Chief.MPaas.Dtos.userInput;
import com.Chief.MPaas.Services.DockerService;
import com.Chief.MPaas.Services.GitService;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class Controller {
    DockerService dockerService;
    GitService gitService;

    public Controller(DockerService dockerService,GitService gitService) {
        this.dockerService = dockerService;
        this.gitService=gitService;
    }



    @PostMapping("/cloneRepo")
    public void cloneRepo(@RequestBody userInput repoInfo) throws GitAPIException {
        gitService.cloneRepo(repoInfo.getRepoUrl());
    }
}
