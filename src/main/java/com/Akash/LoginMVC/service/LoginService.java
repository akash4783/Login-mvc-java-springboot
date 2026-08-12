package com.Akash.LoginMVC.service;

import com.Akash.LoginMVC.entity.LoginCredentials;
import com.Akash.LoginMVC.repository.LoginCredentialRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    @Autowired
    LoginCredentialRepository repo;
    public LoginCredentials fetchCredentials(String username,String password){
      LoginCredentials loginCredentials=  repo.findById(username).orElse(null);
      if(loginCredentials != null){
          if(loginCredentials.getPassword().equals(password) && loginCredentials.getActive()==1){
              return loginCredentials;
          }
      }
      return null;
    }
}
