package com.SkyLightlabs.shorturl.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.SkyLightlabs.shorturl.Model.Users;
@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
    Users findByEmail(String email);
    @Query("""
            SELECT u.id FROM Users u WHERE u.email=:email
            """)
    Integer emailToId(String email);
}
