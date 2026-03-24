package com.loginregister.LoginRegister.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.loginregister.LoginRegister.entity.Login;

@Repository
public interface LoginRepository extends JpaRepository<Login,Long>{

	
}
