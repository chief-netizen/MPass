package com.Chief.MPaas.Services;

import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;

@Service
public class NginxService {

    private static final String CONFIG_DIR =
            "/opt/homebrew/etc/nginx/servers/";

    public void addRoute(String appName, int port) throws Exception {

        String config = """
            server {
                listen 8080;
                server_name %s.test;

                location / {
                    proxy_pass http://127.0.0.1:%d;

                    proxy_set_header Host $host;
                    proxy_set_header X-Real-IP $remote_addr;
                    proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
                    proxy_set_header X-Forwarded-Proto $scheme;
                }
            }
            """.formatted(appName, port);

        Path path = Path.of(CONFIG_DIR + appName + ".conf");

        Files.writeString(path, config);

        testConfiguration();

        reloadNginx();
    }

    private void testConfiguration() throws Exception {
        Process process = new ProcessBuilder(
                "nginx", "-t"
        ).inheritIO().start();

        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new RuntimeException(
                    "Invalid Nginx configuration"
            );
        }
    }

    private void reloadNginx() throws Exception {
        Process process = new ProcessBuilder(
                "nginx", "-s", "reload"
        ).inheritIO().start();

        int exitCode = process.waitFor();

        if (exitCode != 0) {
            throw new RuntimeException(
                    "Failed to reload Nginx"
            );
        }
    }
}