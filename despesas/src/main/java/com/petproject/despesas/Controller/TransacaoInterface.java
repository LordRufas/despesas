package com.petproject.despesas.Controller;


import com.petproject.despesas.Model.Requests.*;
import com.petproject.despesas.Model.Responses.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface TransacaoInterface {

    ResponseEntity<getTransacaoResponse> getTransacaoByUser(HttpServletRequest request, HttpServletResponse response, @RequestBody GetTransacaoRequest input);

    ResponseEntity<updateTransacaoResponse> updateTrancacaoNome(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoRequest input);

    ResponseEntity<updateTransacaoResponse> updateTrancacao(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoRequest input);

    ResponseEntity<updateTransacaoResponse> updateTrancacaoData(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoRequest input);

    ResponseEntity<updateTransacaoResponse> updateTrancacaoValor(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoRequest input);

    ResponseEntity<updateTransacaoResponse> updateTrancacaoTotal(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoRequest input);

    ResponseEntity<deleteTransacaoResponse> deleteTransacao(HttpServletRequest request, HttpServletResponse response, @RequestBody DeleteTransacaoRequest input);

    ResponseEntity<createTransacaoResponse> createTransacao(HttpServletRequest request, HttpServletResponse response, @RequestBody CreateTransacaoRequest input);

}
