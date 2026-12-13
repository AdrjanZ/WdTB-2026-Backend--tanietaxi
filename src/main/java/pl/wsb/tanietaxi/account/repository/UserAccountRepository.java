package pl.wsb.tanietaxi.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.tanietaxi.account.domain.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
}
