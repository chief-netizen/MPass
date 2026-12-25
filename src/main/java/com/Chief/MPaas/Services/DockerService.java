package com.Chief.MPaas.Services;

import com.Chief.MPaas.Configurations.DockerConfig;
import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.CreateContainerResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class DockerService {
    DockerClient dockerClient;

    public DockerService(DockerClient dockerClient) {
        this.dockerClient = dockerClient;
    }

    @Async("Dockerworkers")
    public CompletableFuture<String> deployContainer(String imageName)  {
        try {
            dockerClient.pullImageCmd(imageName).start().awaitCompletion();

            CreateContainerResponse response = dockerClient.createContainerCmd(imageName).exec();

            dockerClient.startContainerCmd(response.getId()).exec();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return CompletableFuture.completedFuture("Deployed");
    }
}
