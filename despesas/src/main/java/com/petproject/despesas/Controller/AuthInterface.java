package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.LoginRequest;
import com.petproject.despesas.Model.Requests.UserRequest;
import com.petproject.despesas.Model.Responses.LoginResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthInterface {

    ResponseEntity<LoginResponse> doLogin(HttpServletRequest request, HttpServletResponse response, @RequestBody LoginRequest input);

    ResponseEntity<LoginResponse> createUser(HttpServletRequest request,HttpServletResponse response,@RequestBody UserRequest input);

    ResponseEntity<LoginResponse> changePassword(HttpServletRequest request,HttpServletResponse response,@RequestBody UserRequest input) ;

}