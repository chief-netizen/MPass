package com.Chief.MPaas.Services;

import com.Chief.MPaas.Configurations.DockerConfig;
import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.CreateContainerResponse;
import com.github.dockerjava.api.model.ExposedPort;
import com.github.dockerjava.api.model.PortBinding;
import com.github.dockerjava.api.model.Ports;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@Service
public class DockerService {
    DockerClient dockerClient;

    public DockerService(DockerClient dockerClient) {
        this.dockerClient = dockerClient;
    }

    @Async("Dockerworkers")
    public CompletableFuture<String> deployContainer(String location)  {

        String imageId = dockerClient.buildImageCmd()
                .withDockerfile(new File(location, "Dockerfile"))
                .withBaseDirectory(new File(location))
                .withTags(Set.of("my-app:latest"))
                .start()
                .awaitImageId();

        CreateContainerResponse response =
                dockerClient.createContainerCmd(imageId)
                        .withExposedPorts(ExposedPort.tcp(3001))
                        .withPortBindings(
                                new PortBinding(
                                        Ports.Binding.bindPort(8080),
                                        ExposedPort.tcp(3001)
                                )
                        )
                        .exec();

        dockerClient.startContainerCmd(response.getId()).exec();

        return CompletableFuture.completedFuture("Deployed");
    }
}
