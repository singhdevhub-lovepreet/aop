package springaop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import springaop.entity.CustomUser;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<CustomUser, Long> {

    Optional<CustomUser> findByUsername(String username); // SELECT * from user_table where username = username LIMIT 1;

}

// userDetails, userRepository, Entity implements userdetails