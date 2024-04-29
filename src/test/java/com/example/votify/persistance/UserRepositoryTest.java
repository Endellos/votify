//package com.example.votify.persistance;
//import com.example.votify.domain.user.OrganizationAdministrator;
//import com.example.votify.domain.user.User;
//import com.example.votify.domain.user.UserRole;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import java.util.Optional;
//
//import static com.example.votify.domain.user.UserRole.PLATFORM_ADMIN;
//import static org.assertj.core.api.Assertions.assertThat;
//
//@SpringBootTest
//class UserRepositoryTest {
//
//    @Autowired
//    private UserRepository userRepository;
//
//
//    @Test
//    void willFindAUserByUniqueUsername() {
//        // Given
//        User user = new OrganizationAdministrator();
//        user.setUsername("testOrganizationAdministrator");
//        userRepository.save(user);
//
//        // When
//        Optional<User> foundUser = userRepository.findByUsername("testOrganizationAdministrator");
//
//        // Then
//        assertThat(foundUser).isPresent()
//                .hasValueSatisfying(u -> assertThat(u.getUsername()).isEqualTo(user.getUsername()));
//
//        // Cleanup
//        userRepository.delete(user);
//    }
//
//
//
//
//    @Test
//    void findByUsernameAndRole() {
//        // Given
//        User user = new OrganizationAdministrator();
//        user.setUsername("testOrganizationAdministrator");
//        user.setRole(UserRole.ORG_ADMIN);
//        userRepository.save(user);
//
//        // When
//        Optional<User> foundUser = userRepository.findByUsernameAndRole("testOrganizationAdministrator", UserRole.ORG_ADMIN);
//
//        // Then
//        assertThat(foundUser).isPresent()
//                .hasValueSatisfying(u -> assertThat(u.getUsername()).isEqualTo(user.getUsername()));
//
//        // assert that user role is not equal to another role
//        assertThat(foundUser.get().getRole()).isNotEqualTo(PLATFORM_ADMIN);
//
//        // Cleanup
//        userRepository.delete(user);
//    }
//
//}