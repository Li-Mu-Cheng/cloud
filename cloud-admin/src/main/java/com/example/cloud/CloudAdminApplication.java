package com.example.cloud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class CloudAdminApplication {

    public static void main(String[] args) {
        SpringApplication.run(CloudAdminApplication.class, args);
        System.out.println("   _____ _    _  _____ _____ ______  _____ _____ \n" +
                           "  / ____| |  | |/ ____/ ____|  ____|/ ____/ ____|\n" +
                           " | (___ | |  | | |   | |    | |__  | (___| (___  \n" +
                           "  \\___ \\| |  | | |   | |    |  __|  \\___ \\\\___ \\ \n" +
                           "  ____) | |__| | |___| |____| |____ ____) |___) |\n" +
                           " |_____/ \\____/ \\_____\\_____|______|_____/_____/ \n" +
                           "                                                 \n");
    }
}
