package vn.test.vtibackend97_user_management_2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class Vtibackend97UserManagement2Application {

    public static void main(String[] args) {
        SpringApplication.run(Vtibackend97UserManagement2Application.class, args);
    }

}
