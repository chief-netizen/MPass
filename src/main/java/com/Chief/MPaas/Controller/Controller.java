package com.Chief.MPaas.Controller;

import com.Chief.MPaas.Dtos.RepoInfo;
import com.Chief.MPaas.Services.DockerService;
import com.Chief.MPaas.Services.GitService;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
public class Controller {
    DockerService dockerService;
    GitService gitService;

    public Controller(DockerService dockerService,GitService gitService) {
        this.dockerService = dockerService;
        this.gitService=gitService;
    }



    @PostMapping("/cloneRepo")
    public void cloneRepo(@RequestBody RepoInfo repoInfo) throws GitAPIException {
        gitService.cloneRepo(repoInfo.getRepoUrl());
    }
}
