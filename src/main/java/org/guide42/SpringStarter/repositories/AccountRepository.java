package org.guide42.SpringStarter.repositories;

import org.guide42.SpringStarter.models.Account;
import org.guide42.SpringStarter.models.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Post, Long> {

    Account save(Account account);
    
    
    
}
