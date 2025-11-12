package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.TotaisByUserRequest;
import com.petproject.despesas.Model.Responses.TotaisByUserResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface TotaisInterface {

    ResponseEntity<TotaisByUserResponse> getTotaisByUser(HttpServletRequest request, HttpServletResponse response, @RequestBody TotaisByUserRequest input);

    ResponseEntity<TotaisByUserResponse> addTotais(HttpServletRequest request, HttpServletResponse response, @RequestBody TotaisByUserRequest input);

    ResponseEntity<TotaisByUserResponse> updateTotais(HttpServletRequest request, HttpServletResponse response, @RequestBody TotaisByUserRequest input);

    ResponseEntity<TotaisByUserResponse> deleteTotais(HttpServletRequest request, HttpServletResponse response, @RequestBody TotaisByUserRequest input);
}
