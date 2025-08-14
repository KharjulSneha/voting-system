package system.voting.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import system.voting.entities.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    //Role findByRoleName(String roleName);
}
