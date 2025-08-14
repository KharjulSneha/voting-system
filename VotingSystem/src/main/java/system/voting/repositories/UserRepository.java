package system.voting.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import system.voting.entities.User;


@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

    boolean existsByUsername (String username);
    boolean existsByEmailId(String emailId);
}
