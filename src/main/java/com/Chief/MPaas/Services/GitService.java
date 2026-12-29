package com.Chief.MPaas.Services;

import org.eclipse.jgit.api.Git;
import org.eclipse.jgit.api.errors.GitAPIException;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;

@Service
@Async("Gitworkers")
public class GitService {

    DockerService dockerService;

    public GitService(DockerService dockerService) {
        this.dockerService = dockerService;
    }

    public void cloneRepo(String Url) throws GitAPIException {
        String[] location=Url.split("/");

        System.out.println(location[location.length-1]);

        String projectLocation="/Users/Chief/Documents/projects/"+location[location.length-1];

        Git git=Git.cloneRepository().setURI(Url)
                .setDirectory(new File(projectLocation))
                .call();

        dockerService.deployContainer(projectLocation);
    }
}
