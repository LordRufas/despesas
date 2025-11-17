package com.petproject.despesas.Controller;


import com.petproject.despesas.Model.Requests.*;
import com.petproject.despesas.Model.Responses.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface TransacaoInterface {

    ResponseEntity<getTransacaoResponse> getTransacaoByUser(HttpServletRequest request, HttpServletResponse response, @RequestBody getTransacaoRequest input);

    ResponseEntity<updateTransacaoResponse> updateTrancacao(HttpServletRequest request, HttpServletResponse response, @RequestBody updateTransacaoRequest input);

    ResponseEntity<deleteTransacaoResponse> deleteTransacao(HttpServletRequest request, HttpServletResponse response, @RequestBody deleteTransacaoRequest input);

    ResponseEntity<createTransacaoResponse> createTransacao(HttpServletRequest request, HttpServletResponse response, @RequestBody createTransacaoRequest input);

}
