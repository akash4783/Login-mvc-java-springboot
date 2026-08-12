package com.Akash.LoginMVC.repository;

import com.Akash.LoginMVC.entity.LoginCredentials;
import org.springframework.data.repository.CrudRepository;

public interface LoginCredentialRepository extends CrudRepository<LoginCredentials,String> {

}
