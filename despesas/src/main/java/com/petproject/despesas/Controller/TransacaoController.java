package com.petproject.despesas.Controller;

import com.petproject.despesas.Model.Requests.CreateTransacaoRequest;
import com.petproject.despesas.Model.Requests.DeleteTransacaoRequest;
import com.petproject.despesas.Model.Requests.GetTransacaoRequest;
import com.petproject.despesas.Model.Requests.UpdateTransacaoRequest;
import com.petproject.despesas.Model.Responses.createTransacaoResponse;
import com.petproject.despesas.Model.Responses.deleteTransacaoResponse;
import com.petproject.despesas.Model.Responses.getTransacaoResponse;
import com.petproject.despesas.Model.Responses.updateTransacaoResponse;
import com.petproject.despesas.Services.Transacao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.petproject.despesas.Exceptions.Exceptions.missingInputsException;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class TransacaoController implements TransacaoInterface{

    @Autowired
    public Transacao transacao;

    @Autowired
    public TransacaoController(Transacao transacao) {
        this.transacao = transacao;
    }


    @GetMapping("/transacao/byUser")
    @Override
    public ResponseEntity<getTransacaoResponse> getTransacaoByUser(HttpServletRequest request, HttpServletResponse response,@RequestBody GetTransacaoRequest input) {
        if(input.getUserId() == 0){
            return ResponseEntity.badRequest()
                    .body(new getTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.getTransacaoByUser(input.getUserId(), input.isReceita()));
    }

    @PostMapping("/transacao/updateTransacao")
    @Override
    public ResponseEntity<updateTransacaoResponse> updateTrancacao(HttpServletRequest request, HttpServletResponse response,@RequestBody UpdateTransacaoRequest input) {
        if(input.getId() == 0 || input.getDate() == null || input.getTypeId() == 0 || input.getValue() == 0 ){
            return ResponseEntity.badRequest()
                    .body(new updateTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.updateTrancacao(input.getId() ,input.getDate() ,input.getTypeId() ,input.getValue() , input.isReceita()));
    }

    @PostMapping("/transacao/deleteTransacao")
    @Override
    public ResponseEntity<deleteTransacaoResponse> deleteTransacao(HttpServletRequest request, HttpServletResponse response,@RequestBody DeleteTransacaoRequest input) {
        if(input.getId() == 0){
            return ResponseEntity.badRequest()
                    .body(new deleteTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.deleteTransacao(input.getId(), input.isReceita()));
    }

    @PostMapping("/transacao/createTransacao")
    @Override
    public ResponseEntity<createTransacaoResponse> createTransacao(HttpServletRequest request, HttpServletResponse response,@RequestBody CreateTransacaoRequest input) {
        if(input.getUserId() == 0 || input.getDate() == null || input.getTypeId() == 0 || input.getValue() == 0){
            return ResponseEntity.badRequest()
                    .body(new createTransacaoResponse(missingInputsException));
        }
        return ResponseEntity.ok()
                .body(transacao.createTransacao(input.getUserId() ,input.getDate() ,input.getTypeId() ,input.getValue() , input.isReceita()));
    }
}
