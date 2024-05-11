package com.example;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import java.util.logging.Logger;

@SpringBootApplication
@EnableAsync
public class VotifyApplication {

    public static void main(String[] args) {
        SpringApplication.run(VotifyApplication.class, args);
        Logger logger = Logger.getLogger(VotifyApplication.class.getName());
        logger.info("Please visit this link in order to access the webpage on the  localhost" +
                " " + "http://localhost:8080/");
        logger.info("Please visit this link in order to access the webpage in production space" +
                " " + "https://votify.be");
        logger.info("Please visit this link in order to access the webpage in production space" +
                " " + "https://votify.be/register");
        logger.info("Please visit this link in order to access the webpage in production space" +
                " " + "https://votify.be/login");
    }
}
//
