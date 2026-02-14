package com.Practice.App.Dao.Repo;

import com.Practice.App.Entity.UserDetails;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<UserDetails, Long> {
    public List<UserDetails> findByStateCd(String stateCd);
}
