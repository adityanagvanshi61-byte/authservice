package org.example.repository;

import org.example.entitiies.RefreshToken;
import org.example.entitiies.UserInfo;
import org.springframework.data.repository.CrudRepository;

public interface UserRepo extends CrudRepository<UserInfo, String> {

    UserInfo findByUsername(String username);

}
