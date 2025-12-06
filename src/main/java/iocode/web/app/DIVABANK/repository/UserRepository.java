package iocode.web.app.DIVABANK.repository;

import iocode.web.app.DIVABANK.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, String> {

    User findByUsernameIgnoreCase(String username);
}
