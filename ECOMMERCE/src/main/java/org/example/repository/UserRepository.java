package org.example.repository;

import java.util.Optional;

import org.example.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UserRepository extends JpaRepository<UserEntity,Integer> {
	
	Optional<UserEntity> findByGmail(String gmail);
	Optional<UserEntity> findByPassword(String  password);
}
