package com.seyma.SpringBasicsConceptstoApp.repository;

import com.seyma.SpringBasicsConceptstoApp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

}
