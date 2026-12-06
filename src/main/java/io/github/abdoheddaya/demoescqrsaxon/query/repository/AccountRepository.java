package io.github.abdoheddaya.demoescqrsaxon.query.repository;

import io.github.abdoheddaya.demoescqrsaxon.query.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, String> {
}
