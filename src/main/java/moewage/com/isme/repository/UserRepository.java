package moewage.com.isme.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import moewage.com.isme.model.User;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    public User findByAccount(String account);
    public boolean existsByAccount(String account);
    public boolean existsByEmail(String email);

}
