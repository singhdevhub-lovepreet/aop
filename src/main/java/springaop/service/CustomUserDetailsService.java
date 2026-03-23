package springaop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import springaop.entity.CustomUser;
import springaop.repository.UserRepository;

import java.util.Optional;

// todos; how to use spring security chains to bypass some endpoints, to enable CORS

@Service // spring security, UserDetailsService, UserDetails
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public CustomUserDetailsService(UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Optional<CustomUser> user = userRepository.findByUsername(username);

        if(user.isEmpty()){
            throw new UsernameNotFoundException("user not found");
        }

        return user.get();

    }

    public UserDetails insertUser(String name, String password){
        // check user role, check if user already (findByUsername), check if he is under 12 years
        String encodedPassword = passwordEncoder.encode(password);
        System.out.println("User saved with name "+name + " and password "+ password);
        return userRepository.save(CustomUser.builder().username(name).password(encodedPassword).build());
    }

}
