package com.petproject.despesas.Controller;

import com.petproject.despesas.Dto.ControllerDto.LoginBody;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthInterface {

    ResponseEntity<String> doLogin(HttpServletRequest request,HttpServletResponse response,@RequestBody LoginBody input);
}
