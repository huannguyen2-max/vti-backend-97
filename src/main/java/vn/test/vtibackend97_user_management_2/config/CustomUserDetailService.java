package vn.test.vtibackend97_user_management_2.config;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import vn.test.vtibackend97_user_management_2.repository.UserRepository;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CustomUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    // encrypt
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        vn.test.vtibackend97_user_management_2.entity.User user = userRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("Khong tim thay user");
        }

        String role = user.getRole();
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role); // ROLE_ADMIN


        // GrantedAuthority
        // ROLE (ADMIN/EMPLOYEE, ...) => ROLE_ADMIN, ROLE_EMPLOYEE
        return new User(username, user.getPassword(), List.of(authority));
    }
}
