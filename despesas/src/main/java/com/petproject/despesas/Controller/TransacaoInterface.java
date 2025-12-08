package com.petproject.despesas.Controller;


import com.petproject.despesas.Model.Requests.*;
import com.petproject.despesas.Model.Responses.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface TransacaoInterface {

    ResponseEntity<getTransacaoResponse> getTransacaoByUser(HttpServletRequest request, HttpServletResponse response, @RequestBody GetTransacaoRequest input);

    ResponseEntity<getTransacaoResponse> getTransacaoByUserAndDate(HttpServletRequest request, HttpServletResponse response, @RequestBody GetTransacaoRequest input);

    // ResponseEntity<updateTransacaoResponse> updateTransacao(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoRequest input);

    ResponseEntity<updateTransacaoResponse> updateTransacaoNome(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoByNomeRequest input);

    ResponseEntity<updateTransacaoResponse> updateTransacaoData(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoByDataRequest input);

    ResponseEntity<updateTransacaoResponse> updateTransacaoValor(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoByValorRequest input);

    ResponseEntity<updateTransacaoResponse> updateTransacaoTotal(HttpServletRequest request, HttpServletResponse response, @RequestBody UpdateTransacaoByTotalRequest input);

    ResponseEntity<deleteTransacaoResponse> deleteTransacao(HttpServletRequest request, HttpServletResponse response, @RequestBody DeleteTransacaoRequest input);

    ResponseEntity<createTransacaoResponse> createTransacao(HttpServletRequest request, HttpServletResponse response, @RequestBody CreateTransacaoRequest input);

}
