//package com.example;
//
//
//
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
//import org.springframework.test.context.DynamicPropertyRegistry;
//import org.springframework.test.context.DynamicPropertySource;
//import org.testcontainers.containers.GenericContainer;
//import org.testcontainers.containers.PostgreSQLContainer;
//import org.testcontainers.junit.jupiter.Container;
//import org.testcontainers.junit.jupiter.Testcontainers;
//import org.testcontainers.utility.DockerImageName;
//
//
//@SpringBootTest
//@Testcontainers
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//class VotifyApplicationTests {
//
//    @Container
//    @ServiceConnection
//    public static PostgreSQLContainer<PostgresqlContainer> postgres = PostgresqlContainer.getInstance();
//
//    @Test
//    void checkTestContainer() {
//        assert(postgres.isCreated());
//        assert(postgres.isRunning());
//
//
//    }
//
//
//    @Test
//    void contextLoads() {
//    }
//
//}
