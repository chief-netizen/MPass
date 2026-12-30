package com.Chief.MPaas.Services;

import com.Chief.MPaas.Entities.repoInfo;
import com.Chief.MPaas.repository.repoRepository;
import com.github.dockerjava.api.DockerClient;
import com.github.dockerjava.api.command.CreateContainerResponse;
import com.github.dockerjava.api.model.ExposedPort;
import com.github.dockerjava.api.model.PortBinding;
import com.github.dockerjava.api.model.Ports;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.File;
import java.time.Instant;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

@Service
public class DockerService {
    DockerClient dockerClient;
    repoRepository repository;

    public DockerService(DockerClient dockerClient,repoRepository repository) {
        this.dockerClient = dockerClient;
        this.repository=repository;
    }

    @Async("Dockerworkers")
    public CompletableFuture<String> deployContainer(String location)  {
        boolean Error=false;
        String imageId = dockerClient.buildImageCmd()
                .withDockerfile(new File(location, "Dockerfile"))
                .withBaseDirectory(new File(location))
                .withTags(Set.of("my-app:latest"))
                .start()
                .awaitImageId();

        CreateContainerResponse containerId =
                dockerClient.createContainerCmd(imageId)
                        .withExposedPorts(ExposedPort.tcp(3001))
                        .withPortBindings(
                                new PortBinding(
                                        Ports.Binding.bindPort(8081),
                                        ExposedPort.tcp(3001)
                                )
                        )
                        .exec();


        try {
            dockerClient.startContainerCmd(containerId.getId()).exec();

            System.out.println("AFTER START");

        } catch (Exception e) {
            System.out.println("DOCKER ERROR");
            Error=true;
            e.printStackTrace();
        }

        if(Error){
            repoInfo repoinfo=new repoInfo(imageId, containerId.getId(), location, Instant.now(),"Deployement Failed");
            repository.save(repoinfo);
        }else{
            repoInfo repoinfo=new repoInfo(imageId, containerId.getId(), location, Instant.now(),"Deployed");
            repository.save(repoinfo);

        }



        return CompletableFuture.completedFuture("Deployed");
    }
}
