package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.AddTotaisRequest;
import com.petproject.despesas.Model.Requests.DeleteTotaisRequest;
import com.petproject.despesas.Model.Requests.TotaisByUserRequest;
import com.petproject.despesas.Model.Requests.UpdateTotaisRequest;
import com.petproject.despesas.Model.Responses.AddTotaisResponse;
import com.petproject.despesas.Model.Responses.DeleteTotaisResponse;
import com.petproject.despesas.Model.Responses.TotaisByUserResponse;
import com.petproject.despesas.Model.Responses.UpdateTotaisResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface TotaisInterface {

    ResponseEntity<TotaisByUserResponse> getTotaisByUser(HttpServletRequest request, HttpServletResponse response, @RequestBody TotaisByUserRequest input);

    ResponseEntity<AddTotaisResponse> addTotais(HttpServletRequest request, HttpServletResponse response, AddTotaisRequest input) ;

    ResponseEntity<UpdateTotaisResponse> updateValorTotal(HttpServletRequest request, HttpServletResponse response, UpdateTotaisRequest input) ;

    ResponseEntity<UpdateTotaisResponse> updateNomeTotal(HttpServletRequest request, HttpServletResponse response, UpdateTotaisRequest input) ;

    ResponseEntity<UpdateTotaisResponse> subtractValorTotal(HttpServletRequest request, HttpServletResponse response, UpdateTotaisRequest input) ;

    ResponseEntity<UpdateTotaisResponse> changeValorTotal(HttpServletRequest request, HttpServletResponse response, UpdateTotaisRequest input) ;

    ResponseEntity<DeleteTotaisResponse> deleteTotais(HttpServletRequest request, HttpServletResponse response, DeleteTotaisRequest input) ;

}