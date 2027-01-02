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
    NginxService nginxService;

    public DockerService(DockerClient dockerClient,repoRepository repository,NginxService nginxService) {
        this.dockerClient = dockerClient;
        this.repository=repository;
        this.nginxService=nginxService;
    }

    @Async("Dockerworkers")
    public CompletableFuture<String> deployContainer(String location) throws Exception {
        boolean Error=false;
        String imageId = dockerClient.buildImageCmd()
                .withDockerfile(new File(location, "Dockerfile"))
                .withBaseDirectory(new File(location))
                .withTags(Set.of("my-app:latest"))
                .start()
                .awaitImageId();

        CreateContainerResponse containerId =
                dockerClient.createContainerCmd(imageId)
                        .withExposedPorts(ExposedPort.tcp(80))
                        .withPortBindings(
                                new PortBinding(
                                        Ports.Binding.bindPort(8083),
                                        ExposedPort.tcp(80)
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

        nginxService.addRoute("Hello",8083);
        return CompletableFuture.completedFuture("Deployed");
    }
}
