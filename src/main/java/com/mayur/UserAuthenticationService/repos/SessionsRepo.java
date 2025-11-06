package com.mayur.UserAuthenticationService.repos;

import com.mayur.UserAuthenticationService.models.Sessions;
import com.mayur.UserAuthenticationService.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SessionsRepo extends JpaRepository<Sessions, Long> {

    Optional<Sessions> findByTokenAndUser_Id(String token,Long userId);
}
