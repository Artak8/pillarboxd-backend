
package com.artak.pillarboxd.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "cors.allowed-origins=http://192.168.1.49:5173"
})
@AutoConfigureMockMvc
class SecurityConfigTest {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserDetailsService userDetailsService;

    // In-memory guest user

    @Test
    void guestUserShouldExist() {
        UserDetails guest = userDetailsService.loadUserByUsername("guest");

        assertThat(guest).isNotNull();
        assertThat(guest.getUsername()).isEqualTo("guest");
        assertThat(guest.getAuthorities())
                .extracting("authority")
                .containsExactly("ROLE_USER");
    }

    @Test
    void guestUserShouldHaveCorrectPassword() {
        UserDetails guest = userDetailsService.loadUserByUsername("guest");

        assertThat(passwordEncoder.matches("password", guest.getPassword()))
                .isTrue();
    }

    //TODO: Add more unit and integration tests
}